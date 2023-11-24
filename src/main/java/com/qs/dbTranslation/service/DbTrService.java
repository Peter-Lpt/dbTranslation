package com.qs.dbTranslation.service;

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
	String getCreateSql(String dbName, String tableName, String dbType);
}
