package com.qs.db.translation.db.util;

import com.qs.db.translation.db.model.DbColumnInfoModel;
import com.qs.db.translation.db.model.DbIndexModel;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.db.model.DbTableModel;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 处理工具类
 *
 * @author qs
 */
public class DbTrUtil {

    /**
     * 组装db信息 到map中
     */
    public static Map<String, DbTableInfo> wrapperDbInfoToMap(List<String> tableList, List<DbColumnInfoModel> columnInfo, List<DbIndexModel> indexModels, List<DbTableModel> tableModels) {
        // column map
        Map<String, List<DbColumnInfoModel>> tableAndColumnModelMap = columnInfo.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
        if (tableAndColumnModelMap.size() != tableList.size()) {
            throw new RuntimeException("表未找到");
        }
        // index map
        Map<String, List<DbIndexModel>> tableAndIndexModelMap = indexModels.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
        // table map
        Map<String, DbTableModel> tableAndModelMap = new HashMap<>();
        if (tableModels != null) {
            for (DbTableModel tableModel : tableModels) {
                tableAndModelMap.put(tableModel.getTableName().toUpperCase(), tableModel);
            }
        }
        Map<String, DbTableInfo> map = new HashMap<>(tableList.size());
        for (String tableName : tableList) {
            tableName = tableName.toUpperCase();
            map.put(tableName, new DbTableInfo(tableAndColumnModelMap.get(tableName), tableAndIndexModelMap.get(tableName), tableAndModelMap.get(tableName).getTableComment()));
        }
        return map;
    }
}
