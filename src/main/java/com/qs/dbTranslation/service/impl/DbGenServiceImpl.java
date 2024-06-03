package com.qs.dbTranslation.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.db.context.DbTrStrategyApi;
import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbIndexModel;
import com.qs.dbTranslation.db.model.DbTableInfo;
import com.qs.dbTranslation.db.util.DbTrUtil;
import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.context.DbGenCodeManager;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.util.DbGenCodeUtil;
import com.qs.dbTranslation.mapper.DbTrMapper;
import com.qs.dbTranslation.service.DbGenService;
import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.resource.FileResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbGenServiceImpl implements DbGenService {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbGenServiceImpl.class);

    @Resource
    private DbTrMapper dbTrMapper;

    @Override
    public void generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames) {
        if (tableNames == null) {
            throw new RuntimeException("表名称不能为空");
        }
        List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
        tableList.removeIf(String::isEmpty);

        removeSuffix = removeSuffix == null ? "" : removeSuffix;

        DbGenCodeApi genCodeApi = DbGenCodeManager.getInstance(templateKey);
        DbGenConfModel confModel = genCodeApi.templateFileConfig();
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

        // 过滤指定文件
        List<String> filterFileNameList = new ArrayList<>();
        if (filterFileNames != null) {
            filterFileNameList = new ArrayList<>(Arrays.asList(filterFileNames.split(",")));
            filterFileNameList.removeIf(String::isEmpty);
        }
        List<String> finalFilterFileNameList = filterFileNameList;
        List<File> fileList = FileUtil.loopFiles(file, pathname -> !finalFilterFileNameList.contains(pathname.getName()));
        // 获取db表信息
        Map<String, DbTableInfo> infoMap = wrapperDbTableInfo(dbName, tableList);

        Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
        Set<String> dbTypes = map.keySet();
        // 删除前缀后的表名
        JSONObject tempInfo = genCodeApi.getTemplateInfoData(dbTypes, infoMap, removeSuffix);
        JSONArray tableInfos = new JSONArray();
        JSONObject tableInfo = new JSONObject();
        for (String tableName : infoMap.keySet()) {
            tableInfo.put("halfTableNameUnder", DbGenCodeUtil.getHalfTableNameUnder(tableName));
            tableInfo.put("upCamelTableName", DbGenCodeUtil.getUpCamelTableName(tableName));
            tableInfos.add(tableInfo);
        }
        // 生成代码到文件中
        DbGenCodeUtil.genCodeIntoFile(gt, file.getParent(), fileList, tableList, confModel, removeSuffix, tempInfo, tableInfos);
    }

    @Override
    public ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey) {
        // 创建临时目录来存储ZIP文件
        File zip = ZipUtil.zip(new File(DbGenCodeUtil.getOutputPath(), templateKey));
        String fileName = "genCode.zip";
        // 设置响应头
        FileSystemResource resource = new FileSystemResource(zip);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
                .body(resource);
    }

    /**
     * 数据库数据查询 组装
     */
    private Map<String, DbTableInfo> wrapperDbTableInfo(String dbName, List<String> tableList) {
        // 获取列表信息
        List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfoByTableList(dbName, tableList);
        // tableAndModelMap
        List<DbIndexModel> indexModels = dbTrMapper.getIndexInfoByTableList(dbName, tableList);

        return DbTrUtil.wrapperDbInfoToMap(tableList, columnInfo, indexModels);
    }

}
