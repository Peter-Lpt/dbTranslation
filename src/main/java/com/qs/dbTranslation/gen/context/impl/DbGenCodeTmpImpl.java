package com.qs.dbTranslation.gen.context.impl;

import cn.hutool.core.text.NamingCase;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbTableInfo;
import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.model.DbGenFileRuleModel;
import com.qs.dbTranslation.gen.util.DbGenCodeUtil;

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
        Map<String, DbGenFileRuleModel> fileRuleModelMap = new HashMap<>();
        fileRuleModelMap.put("Adapter.java", new DbGenFileRuleModel(true));
        DbGenFileRuleModel defaultFileRuleModel = new DbGenFileRuleModel();
        defaultFileRuleModel.setTableGenFlag(true);
        defaultFileRuleModel.setDbTypeGenFlag(false);

        DbGenConfModel confModel = new DbGenConfModel();
        confModel.setOtherFileDefaultRuleFlag(true);
        confModel.setFileNameGenRuleMap(fileRuleModelMap);
        return confModel;
    }

    @Override
    public JSONObject getTemplateInfoData(Set<String> dbTypes, Map<String, DbTableInfo> infoMap, String removeSuffix, String packagePath, String paramsInfo) {
        JSONObject paramsInfoJo = JSONObject.parseObject(paramsInfo);
        if (paramsInfoJo == null) {
            paramsInfoJo = new JSONObject();
        }

        JSONArray tableInfos = new JSONArray();
        JSONObject tableInfo = new JSONObject();
        for (String tableName : infoMap.keySet()) {
            // 移除前缀
            tableName = tableName.replace(removeSuffix, "");
            tableInfo.put("halfTableNameUnder", DbGenCodeUtil.getHalfTableNameUnder(tableName));
            tableInfo.put("upCamelTableName", NamingCase.toPascalCase(tableName));
            tableInfos.add(tableInfo);
        }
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
            String unitUpCamelTableName = paramsInfoJo.getString("unitUpCamelTableName");
            resultJo.put("unitUpCamelTableName", unitUpCamelTableName == null ? " " : unitUpCamelTableName);
            resultJo.put("packagePath", packagePath);
            resultJo.put("modelPath", packagePath + ".model");
            String appConstant = paramsInfoJo.getString("appConstant");
            resultJo.put("appConstant", appConstant == null ? " " : appConstant);
            resultJo.put("tableInfos", tableInfos);
            result.put(tableName, resultJo);
        }
        return result;
    }
}
