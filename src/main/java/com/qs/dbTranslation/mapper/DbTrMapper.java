package com.qs.dbTranslation.mapper;

import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbForeignKeyModel;
import com.qs.dbTranslation.db.model.DbIndexModel;
import com.qs.dbTranslation.db.model.DbTableModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DB mapper映射
 *
 * @author qs
 */
@Mapper
@Component
public interface DbTrMapper {

    /**
     * 获取表列信息集合
     *
     * @param dbName    数据库名
     * @param tableName 表名
     * @return 列信息 DbColumnInfoModel
     */
    List<DbColumnInfoModel> getColumnInfo(@Param("dbName") String dbName, @Param("tableName") String tableName);

    /**
     * 获取外键信息
     *
     * @param dbName    数据库名
     * @param tableName 表名
     * @return 列信息 DbForeignKeyModel
     */
    List<DbForeignKeyModel> getForeignerInfo(@Param("dbName") String dbName, @Param("tableName") String tableName);

    /**
     * 获取外键信息
     *
     * @param dbName    数据库名
     * @param tableName 表名
     * @return 列信息 DbForeignKeyModel
     */
    List<DbIndexModel> getIndexInfo(@Param("dbName") String dbName, @Param("tableName") String tableName);

    /**
     * 获取表列信息集合
     *
     * @param dbName    数据库名
     * @param tableList 表名集合
     * @return 列信息 DbColumnInfoModel
     */
    List<DbColumnInfoModel> getColumnInfoByTableList(String dbName, List<String> tableList);

    /**
     * 获取外键信息
     *
     * @param dbName    数据库名
     * @param tableList 表名集合
     * @return 列信息 DbForeignKeyModel
     */
    List<DbIndexModel> getIndexInfoByTableList(String dbName, List<String> tableList);

    /**
     * 获取表信息
     *
     * @param dbName    数据库名
     * @param tableList 表名集合
     * @return 表信息 DbTableModel
     */
    List<DbTableModel> getTableInfo(String dbName, List<String> tableList);
}
