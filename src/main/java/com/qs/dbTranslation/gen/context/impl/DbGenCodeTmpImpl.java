package com.qs.dbTranslation.gen.context.impl;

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
    public JSONObject getTemplateInfoData(Set<String> dbTypes, Map<String, DbTableInfo> infoMap, String removeSuffix) {
        JSONArray tableInfos = new JSONArray();
        JSONObject tableInfo = new JSONObject();
        for (String tableName : infoMap.keySet()) {
            tableInfo.put("halfTableNameUnder", DbGenCodeUtil.getHalfTableNameUnder(tableName));
            tableInfo.put("upCamelTableName", DbGenCodeUtil.getUpCamelTableName(tableName));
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
            resultJo.put("upCamelTableName", DbGenCodeUtil.getUpCamelTableName(tableName));
            JSONArray fieldInfos = new JSONArray();
            List<String> allParamsList = new ArrayList<>();
            for (DbColumnInfoModel columnInfoModel : columnInfo) {
                String columnName = columnInfoModel.getColumnName();
                // type 需要映射
                String columnType = columnInfoModel.getColumnType();
                JSONObject fieldJo = new JSONObject();
                fieldJo.put("fieldComment", columnInfoModel.getColumnComment());
                fieldJo.put("upFieldName", columnName.toUpperCase());
                fieldJo.put("fieldType", DbGenCodeUtil.fieldTypeDb2Java(columnType));
                fieldJo.put("camelField", columnName);
                fieldJo.put("upCamelField", StrUtil.toCamelCase(columnName));
                fieldJo.put("upFieldNameUnder", StrUtil.toCamelCase(columnName).toUpperCase());
                fieldInfos.add(fieldJo);
                allParamsList.add(columnName.toUpperCase());
            }
            resultJo.put("fieldInfos", fieldInfos);
            resultJo.put("allParams", String.join(",", allParamsList));
            resultJo.put("tableComment", tableComment);
            resultJo.put("unitUpCamelTableName", "参数传递");
            resultJo.put("daoPath", "com.actionsoft.apps.coe.pmi.dao");
            resultJo.put("dbConstPath", "com.actionsoft.apps.coe.pmi.const.db");
            resultJo.put("modelPath", "com.actionsoft.apps.coe.pmi.model");
            resultJo.put("appConstant", "PmiConstant");
            resultJo.put("tableInfos", tableInfos);
            result.put(tableName, resultJo);
        }
        return result;
    }
}
