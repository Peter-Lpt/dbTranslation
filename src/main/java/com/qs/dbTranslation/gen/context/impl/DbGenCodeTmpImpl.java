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
        JSONObject tableInfos = new JSONObject();
        for (Map.Entry<String, DbTableInfo> entry : infoMap.entrySet()) {
            String tableName = entry.getKey();
            DbTableInfo value = entry.getValue();
            List<DbColumnInfoModel> columnInfo = value.getColumnInfo();

            JSONObject tableInfo = new JSONObject();
            tableInfo.put("tableName", tableName);
            // 移除前缀
            tableName = tableName.replace(removeSuffix, "");
            tableInfo.put("upCamelTableName", DbGenCodeUtil.getUpCamelTableName(tableName));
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
            tableInfo.put("fieldInfos", fieldInfos);
            tableInfo.put("allParams", String.join(",", allParamsList));
            tableInfo.put("tableComment", "表注释待定");
            tableInfo.put("unitUpCamelTableName", "参数传递");
            tableInfo.put("daoPath", "com.actionsoft.apps.coe.pmi.dao");
            tableInfo.put("dbConstPath", "com.actionsoft.apps.coe.pmi.const.db");
            tableInfo.put("modelPath", "com.actionsoft.apps.coe.pmi.model");
            tableInfo.put("appConstant", "PmiConstant");
            tableInfos.put(tableName, tableInfo);
        }
        return tableInfos;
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
        map.put("unitUpCamelTableName", "PalNotice");
        map.put("tableInfos", tableInfos);
        map.put("appConstant", "PmiConstant");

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
