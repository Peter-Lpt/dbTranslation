package com.qs.db.translation.service;

import com.qs.db.translation.db.model.DbTrSqlResponse;
import com.qs.db.translation.model.DataResponse;
import com.qs.db.translation.model.SuccessResponse;

import java.util.List;

/**
 * DB 服务类
 *
 * @author qs
 */
public interface DbTrService {

    /**
     * 生成创建sql
     *
     * @param dbName    数据库名
     * @param tableName 表名
     * @param dbType    数据库类型
     * @return sql 字符串
     */
    String queryCreateSql(String dbName, String tableName, String dbType);

    /**
     * 生成创建sql
     *
     * @param dbName    数据库名
     * @param tableName 表名
     * @param fields    字段str
     * @param dbTypes   数据库类型
     * @param optType   操作类型 add,modify
     */
    DataResponse queryAlterSql(String dbName, String tableName, String fields, String dbTypes, String optType);

    /**
     * 多个表 生成alter sql
     *
     * @param dbName      数据库名
     * @param tableFields 表字段映射
     * @param dbTypes     数据库类型
     * @param dirPath     指定目录
     * @param writeMode   写入方式 cover 覆盖、add 追加、skip 跳过。 默认跳过
     * @param optType     操作类型 add,modify
     */
    DataResponse generateAlterWriteDirSql(String dbName, String tableFields, String dbTypes, String dirPath, String writeMode, String optType);

    /**
     * 生成sql 全部
     *
     * @param dbName     数据库名
     * @param tableNames 表名
     * @return map 类型和sql映射map
     */
    List<DbTrSqlResponse> queryAllCreateSql(String dbName, String tableNames);

    /**
     * 生成sql 并将对应实现写入到指定目录
     *
     * @param dbName     数据库名
     * @param tableNames 表名
     * @param dirPath    指定目录
     * @param writeMode  写入方式 cover 覆盖、add 追加、skip 跳过。 默认跳过
     * @param dbTypes    数据库类型集合
     */
    void generateWriteDirSql(String dbName, String tableNames, String dirPath, String writeMode, String dbTypes);

    /**
     * 转化sql 并将对应实现写入到指定目录
     *
     * @param sql       指定sql
     * @param dirPath   指定目录
     * @param writeMode 写入方式 cover 覆盖、add 追加、skip 跳过。 默认跳过
     */
    void invertSqlWriteDir(String sql, String dirPath, String writeMode);

    /**
     * 转化sql 并将对应实现写入到指定目录
     *
     * @param sql       指定sql
     * @param dirPath   指定目录
     * @param writeMode 写入方式 cover 覆盖、add 追加、skip 跳过。 默认跳过
     * @param dbType    数据库类型
     */
    void invertSqlWriteDirByDbType(String sql, String dirPath, String writeMode, String dbType);
}
