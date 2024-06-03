package com.qs.dbTranslation.db.util;

import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbIndexModel;
import com.qs.dbTranslation.db.model.DbTableInfo;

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

    public static Map<String, DbTableInfo> wrapperDbInfoToMap(List<String> tableList, List<DbColumnInfoModel> columnInfo, List<DbIndexModel> indexModels) {
        // column map
        Map<String, List<DbColumnInfoModel>> tableAndColumnModelMap = columnInfo.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
        // index map
        Map<String, List<DbIndexModel>> tableAndIndexModelMap = indexModels.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
        Map<String, DbTableInfo> map = new HashMap<>(tableList.size());
        for (String tableName : tableList) {
            tableName = tableName.toUpperCase();
            map.put(tableName, new DbTableInfo(tableAndColumnModelMap.get(tableName), tableAndIndexModelMap.get(tableName)));
        }
        return map;
    }
}
