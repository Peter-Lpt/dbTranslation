package com.qs.dbTranslation.gen.context.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.text.NamingCase;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbTableInfo;
import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.rule.context.AbstractDbGenRuleImpl;
import com.qs.dbTranslation.gen.rule.context.DbGenRuleApi;
import com.qs.dbTranslation.gen.util.DbGenCodeUtil;
import org.beetl.core.GroupTemplate;

import java.io.File;
import java.util.*;

public class DbGenCodeTmpImpl implements DbGenCodeApi {
    /**
     * 默认 路径在 resources
     */
    @Override
    public String templatePath() {
        return "beetl/template/tmp";
    }

    @Override
    public DbGenConfModel templateFileConfig() {
        DbGenConfModel confModel = new DbGenConfModel();
        confModel.setOtherFileDefaultRuleFlag(true);
        Map<String, DbGenRuleApi> pathMap = new HashMap<>();
        pathMap.put("Adapter.java", new AbstractDbGenRuleImpl() {
            @Override
            public String getFileName(String dbType, String tableName, String fileName) {
                return dbType + File.separator + DbGenCodeUtil.getUpCamelTableName(tableName) + fileName;
            }

            @Override
            public Boolean dbTypeFlag() {
                return true;
            }

        });

        pathMap.put("Factory.java", new AbstractDbGenRuleImpl() {
            @Override
            public void genCode(GroupTemplate gt, String outputPath, String rootPath, File templateFile, Collection<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo) {
                String fileName = templateFile.getName();
                String path = templateFile.getPath().replace("src/main/resources/", "");
                // 获取输出的名称
                String outputFileName = fileName;
                JSONObject genDataInfo = templateInfo.getJSONObject("default");
                String unitUpCamelTableName = genDataInfo.getString("unitUpCamelTableName");
                if (unitUpCamelTableName != null) {
                    outputFileName = unitUpCamelTableName + fileName;
                }
                String content = super.genCode(gt, path, genDataInfo);
                FileUtil.writeUtf8String(content, new File(rootPath, outputFileName));
            }
        });
        confModel.setSpecialFileMap(pathMap);
        return confModel;
    }

    @Override
    public JSONObject getTemplateInfoData(Collection<String> dbTypes, Map<String, DbTableInfo> infoMap, String removeSuffix, String packagePath, JSONObject paramsInfo) {
        JSONArray tableInfos = new JSONArray();
        JSONObject tableInfo = new JSONObject();
        for (String tableName : infoMap.keySet()) {
            // 移除前缀
            tableName = tableName.replace(removeSuffix, "");
            tableInfo.put("halfTableNameUnder", DbGenCodeUtil.getHalfTableNameUnder(tableName));
            tableInfo.put("upCamelTableName", NamingCase.toPascalCase(tableName));
            tableInfos.add(tableInfo);
        }
        // 添加默认 数据
        JSONObject defaultJo = new JSONObject();
        defaultJo.put("packagePath", packagePath);
        defaultJo.put("modelPath", packagePath + ".model");
        String unitUpCamelTableName = paramsInfo.getString("unitUpCamelTableName");
        defaultJo.put("unitUpCamelTableName", unitUpCamelTableName == null ? " " : unitUpCamelTableName);
        String appConstant = paramsInfo.getString("appConstant");
        defaultJo.put("appConstant", appConstant == null ? " " : appConstant);
        defaultJo.put("tableInfos", tableInfos);

        JSONObject result = new JSONObject();
        for (Map.Entry<String, DbTableInfo> entry : infoMap.entrySet()) {
            String tableName = entry.getKey();
            DbTableInfo value = entry.getValue();
            List<DbColumnInfoModel> columnInfo = value.getColumnInfo();
            String tableComment = value.getTableComment();

            JSONObject resultJo = new JSONObject();
            resultJo.put("tableName", tableName);
            // 移除前缀
            tableName = tableName.replace(removeSuffix, "");
            resultJo.put("upCamelTableName", NamingCase.toPascalCase(tableName));
            JSONArray fieldInfos = new JSONArray();
            List<String> allParamsList = new ArrayList<>();
            for (DbColumnInfoModel columnInfoModel : columnInfo) {
                String columnName = columnInfoModel.getColumnName().toLowerCase();
                // type 需要映射
                String columnType = columnInfoModel.getColumnType();
                JSONObject fieldJo = new JSONObject();
                fieldJo.put("fieldComment", columnInfoModel.getColumnComment());
                fieldJo.put("upFieldName", columnName.toUpperCase());
                fieldJo.put("fieldType", DbGenCodeUtil.fieldTypeDb2Java(columnType));
                fieldJo.put("camelField", NamingCase.toCamelCase(columnName));
                fieldJo.put("upCamelField", NamingCase.toPascalCase(columnName));
                fieldJo.put("upFieldNameUnder", StrUtil.toUnderlineCase(columnName).toUpperCase());
                fieldInfos.add(fieldJo);
                allParamsList.add(columnName.toUpperCase());
            }
            resultJo.put("fieldInfos", fieldInfos);
            resultJo.put("allParams", String.join(",", allParamsList));
            resultJo.put("tableComment", tableComment);
            result.put(tableName, resultJo);
            // 添加默认default的参数
            result.put("default", defaultJo);
        }
        return result;
    }
}
