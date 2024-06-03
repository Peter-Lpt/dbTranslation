package com.qs.dbTranslation.gen.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.db.context.DbTrStrategyApi;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.model.DbGenFileRuleModel;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Template;
import org.beetl.core.resource.FileResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * db 生成代码 工具类
 *
 * @author qs
 */
public class DbGenCodeUtil {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbGenCodeUtil.class);

    /**
     * 将代码生成到 指定文件中
     */
    public static void genCodeIntoFile(GroupTemplate gt, String parentPath, List<File> fileList, List<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject tempInfo, JSONArray tableInfos) {
        File outputFile = new File(DbGenCodeUtil.getOutputPath());
        if (!outputFile.exists()) {
            boolean mkdirs = outputFile.mkdirs();
            if (mkdirs) {
                LOGGER.info("输出文件夹创建成功");
            } else {
                return;
            }
        }
        Map<String, DbGenFileRuleModel> fileNameGenRuleMap = confModel.getFileNameGenRuleMap();
        for (File templateFile : fileList) {
            String rootPath = outputFile.getPath() + File.separator + templateFile.getParent().replace(parentPath, "");
            String path = templateFile.getPath().replace("src/main/resources/", "");
            Boolean dbTypeGenFlag = false;
            Boolean tableGenFlag = false;
            String fileName = templateFile.getName();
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
            if (tableGenFlag) {
                if (dbTypeGenFlag) {
                    Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
                    Set<String> dbTypes = map.keySet();
                    for (String dbType : dbTypes) {
                        for (String tableName : tableList) {
                            tableName = tableName.replace(removeSuffix, "");
                            String outputFileName = dbType + File.separator + getUpCamelTableName(tableName) + fileName;
                            JSONObject genDataInfo = tempInfo.getJSONObject(tableName);
                            genDataInfo.put("tableInfos", tableInfos);
                            String content = genCode(gt, path, genDataInfo);
                            FileUtil.writeUtf8String(content, new File(rootPath, outputFileName));
                        }
                    }
                } else {
                    for (String tableName : tableList) {
                        tableName = tableName.replace(removeSuffix, "");
                        String outputFileName = getUpCamelTableName(tableName) + fileName;
                        JSONObject genDataInfo = tempInfo.getJSONObject(tableName);
                        genDataInfo.put("tableInfos", tableInfos);
                        String content = genCode(gt, path, genDataInfo);
                        FileUtil.writeUtf8String(content, new File(rootPath, outputFileName));
                    }
                }
            }
        }
    }

    public static String genCode(GroupTemplate gt, String filePath, Map<String, Object> map) {
        // 获取模板
        Template t = gt.getTemplate(filePath);
        t.binding(map);
        return t.render();
    }

    /**
     * 驼峰，首字母大写
     */
    public static String getUpCamelTableName(String tableName) {
        return StrUtil.upperFirst(StrUtil.toCamelCase(tableName));
    }

    /**
     * 驼峰 halfTableNameUnder
     */
    public static String getHalfTableNameUnder(String tableName) {
        String camelCase = StrUtil.toCamelCase(tableName, '_').toUpperCase();
        return camelCase.substring(camelCase.indexOf('_') + 1);
    }

    static Map<String, String> map = new HashMap<>();

    static {
        map.put("int", "Integer");
        map.put("tinyint", "Integer");
        map.put("smallint", "Integer");
        map.put("mediumint", "Integer");
        map.put("bigint", "Long");
        map.put("float", "Long");
        map.put("double", "Long");
        map.put("decimal", "BigDecimal");
        map.put("char", "String");
        map.put("varchar", "String");
        map.put("text", "String");
        map.put("mediumtext", "String");
        map.put("longtext", "String");
        map.put("date", "Timestamp");
        map.put("time", "Timestamp");
        map.put("datetime", "Timestamp");
        map.put("timestamp", "Timestamp");
        map.put("boolean", "Boolean");
        map.put("blob", "String");
        map.put("tinyblob", "String");
        map.put("mediumblob", "String");
        map.put("longblob", "String");
    }

    public static String fieldTypeDb2Java(String dbFieldType) {
        if (dbFieldType.contains("(")) {
            dbFieldType = dbFieldType.substring(0, dbFieldType.lastIndexOf("("));
        }
        return map.getOrDefault(dbFieldType.toLowerCase(), dbFieldType);
    }

    public static String getOutputPath() {
        return new FileResourceLoader("output").getRoot();
    }
}
