package com.qs.db.translation.util;

import com.qs.db.translation.db.model.DbColumnInfoModel;
import com.qs.db.translation.db.model.DbIndexModel;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.db.model.DbTableModel;
import com.qs.db.translation.db.util.DbTrUtil;
import com.qs.db.translation.mapper.DbCommonMapper;
import com.qs.db.translation.mapper.DbTrMapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class DbUtil {

    /**
     * 数据库数据查询 组装
     */
    public static Map<String, DbTableInfo> wrapperDbTableInfo(DbTrMapper dbTrMapper, DbCommonMapper dbCommonMapper, String dbName, List<String> tableList) {
        // 获取列表信息
        List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfoByTableList(dbName, tableList);
        // tableAndModelMap
        List<DbIndexModel> indexModels = dbTrMapper.getIndexInfoByTableList(dbName, tableList);
        // 表信息
        List<DbTableModel> tableModels = dbCommonMapper.queryTableInfo(dbName, tableList);
        return DbTrUtil.wrapperDbInfoToMap(tableList, columnInfo, indexModels, tableModels);
    }

    /**
     * 获取不为空的 tableName 列表
     */
    public static List<String> getTableNameList(String tableNames) {
        if (tableNames == null || tableNames.isEmpty()) {
            return Collections.emptyList();
        }
        String[] split = tableNames.split(",");
        List<String> tableNameList = new ArrayList<>(split.length);
        for (String s : split) {
            s = s.trim();
            if (!s.isEmpty()) {
                tableNameList.add(s.toUpperCase());
            }
        }
        return tableNameList;
    }
}
