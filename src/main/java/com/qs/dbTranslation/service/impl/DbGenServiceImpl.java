package com.qs.dbTranslation.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Template;
import org.beetl.core.resource.FileResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.db.context.DbTrStrategyApi;
import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.context.DbGenCodeManager;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.model.DbGenFileRuleModel;
import com.qs.dbTranslation.service.DbGenService;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbGenServiceImpl implements DbGenService {

	public static final Logger LOGGER = LoggerFactory.getLogger(DbGenServiceImpl.class);

	@Override
	public void generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames) {
		if (tableNames == null) {
			throw new RuntimeException("表名称不能为空");
		}
		List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
		tableList.removeIf(String::isEmpty);

		List<String> filterFileNameList = new ArrayList<>();
		if (filterFileNames != null) {
			filterFileNameList = new ArrayList<>(Arrays.asList(filterFileNames.split(",")));
			filterFileNameList.removeIf(String::isEmpty);
		}

		removeSuffix = removeSuffix == null ? "" : removeSuffix;

		DbGenCodeApi genCodeApi = DbGenCodeManager.getInstance(templateKey);
		DbGenConfModel confModel = genCodeApi.templateFileConfig();
		Map<String, DbGenFileRuleModel> fileNameGenRuleMap = confModel.getFileNameGenRuleMap();
		String templatePath = genCodeApi.templatePath();
		FileResourceLoader resourceLoader = new FileResourceLoader("src/main/resources");
		Configuration cfg = null;
		try {
			cfg = Configuration.defaultConfiguration();
		} catch (IOException e) {
			LOGGER.error("beetl 配置异常", e);
		}
		GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);

		String root = resourceLoader.getRoot();
		File file = new File(root, templatePath);
		if (!file.exists()) {
			return;
		}
		String outputPath = new FileResourceLoader().getRoot() + "/output";
		File outputFile = new File(outputPath);
		if (!outputFile.exists()) {
			boolean mkdirs = outputFile.mkdirs();
			if (mkdirs) {
				LOGGER.info("输出文件夹创建成功");
			} else {
				return;
			}
		}

		List<File> fileList = FileUtil.loopFiles(file);
		for (File templateFile : fileList) {
			String path = templateFile.getParent().replace(file.getParent(), "");

			Boolean dbTypeGenFlag = false;
			Boolean tableGenFlag = false;
			String fileName = templateFile.getName();
			if (filterFileNameList.contains(fileName)) {
				continue;
			}
			if (fileNameGenRuleMap.containsKey(fileName)) {
				DbGenFileRuleModel ruleModel = fileNameGenRuleMap.get(fileName);
				dbTypeGenFlag = ruleModel.getDbTypeGenFlag();
				tableGenFlag = ruleModel.getTableGenFlag();
			} else {
				Boolean otherFileDefaultRuleFlag = confModel.getOtherFileDefaultRuleFlag();
				if (otherFileDefaultRuleFlag) {
					tableGenFlag = true;
				}
			}
			if (dbTypeGenFlag && tableGenFlag) {
				Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
				Set<String> dbTypes = map.keySet();
				for (String dbType : dbTypes) {
					for (String tableName : tableList) {
						// tableName 处理
						tableName = tableName.replace(removeSuffix, "");
						String tmp = StrUtil.toCamelCase(tableName);
						tmp = StrUtil.upperFirst(tmp);
						String outputFileName = dbType + File.separator + tmp + fileName;
						String content = genCode(gt, templateFile.getAbsolutePath(), getInitMap(""));
						FileUtil.writeUtf8String(content, new File(outputPath + File.separator + path, outputFileName));
					}
				}
			}
			if (tableGenFlag && !dbTypeGenFlag) {
				for (String tableName : tableList) {
					// tableName 处理
					tableName = tableName.replace(removeSuffix, "");
					String tmp = StrUtil.toCamelCase(tableName);
					tmp = StrUtil.upperFirst(tmp);
					String outputFileName = tmp + fileName;
					String content = genCode(gt, templateFile.getAbsolutePath(), getInitMap(""));
					FileUtil.writeUtf8String(content, new File(outputPath + File.separator + path, outputFileName));
				}
			}
		}
	}

	private String genCode(GroupTemplate gt, String filePath, Map<String, Object> map) {
		// 获取模板
		Template t = gt.getTemplate(filePath);
		t.binding(map);
		return t.render();
	}

	public Map<String, Object> getInitMap(String tableName) {
		Map<String, Object> map = new HashMap<>();

		JSONArray tableInfos = new JSONArray();
		JSONObject table1 = new JSONObject();
		table1.put("halfTableNameUnder", "NOTICE_CONFIG");
		table1.put("upCamelTableName", "PalNoticeConfig");
		JSONObject table2 = new JSONObject();
		table2.put("halfTableNameUnder", "NOTICE_MSG");
		table2.put("upCamelTableName", "PalNoticeMsg");
		tableInfos.add(table1);
		tableInfos.add(table2);
		map.put("unitUpCamelTableName", "PalNotice");
		map.put("tableInfos", tableInfos);
		map.put("daoPath", "com.actionsoft.apps.coe.pmi.dao");
		map.put("appConstant", "PmiConstant");

		JSONArray fieldInfo = new JSONArray();
		JSONObject field1 = new JSONObject();
		field1.put("fieldComment", "注释1");
		field1.put("upFieldName", "ID");
		field1.put("fieldType", "String");
		field1.put("camelField", "id");
		field1.put("upCamelField", "id");
		field1.put("upFieldNameUnder", "ID");
		JSONObject field2 = new JSONObject();
		field1.put("fieldComment", "注释2");
		field2.put("fieldType", "String");
		field2.put("camelField", "noticeName");
		field2.put("upCamelField", "NoticeName");
		field2.put("upFieldNameUnder", "NOTICE_NAME");
		field2.put("upFieldName", "APPID");
		fieldInfo.add(field1);
		fieldInfo.add(field2);
		map.put("fieldInfos", fieldInfo);
		map.put("upCamelTableName", "PalNoticeConfig");
		map.put("dbConstPath", "com.actionsoft.apps.coe.pmi.const.db");
		map.put("modelPath", "com.actionsoft.apps.coe.pmi.model");
		map.put("tableName", "PalNoticeCfg");
		map.put("allParams", "allParams");
		map.put("tableComment", "PAL 通知配置");
		map.put("daoPath", "com.actionsoft.apps.coe.pmi.dao");
		return map;
	}

}
