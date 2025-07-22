package com.qs.db.translation.mapper;

import com.qs.db.translation.common.model.DBCommonModel;
import com.qs.db.translation.db.model.DbTableModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DB mapper映射
 *
 * @author qs
 */
@Mapper
@Component
public interface DbCommonMapper {

    /**
     * 查询DB列表
     */
    List<DBCommonModel> queryDbList();

    /**
     * 获取表信息
     *
     * @param dbName    数据库名
     * @param tableList 表名集合
     * @return 表信息 DbTableModel
     */
    List<DbTableModel> queryTableInfo(String dbName, List<String> tableList);
}
