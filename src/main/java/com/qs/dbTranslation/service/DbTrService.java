package com.qs.dbTranslation.service;

import java.util.List;

import com.qs.dbTranslation.model.DbColumnInfoModel;

/**
 * DB 服务类
 *
 * @author qs
 */
public interface DbTrService {

	/**
	 * 获取表列信息集合
	 *
	 * @param tableName 表名
	 * @return 列信息 DbColumnInfoModel
	 */
	List<DbColumnInfoModel> getColumnInfo(String tableName);

	/**
	 * 生成sql
	 *
	 * @param tableName 表名
	 * @param dbType    数据库类型
	 * @return sql 字符串
	 */
	String generateSql(String tableName, String dbType);
}
