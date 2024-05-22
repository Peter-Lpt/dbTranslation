package com.qs.dbTranslation.service;

import java.util.Map;

/**
 * DB 服务类
 *
 * @author qs
 */
public interface DbTrService {

	/**
	 * 生成创建sql
	 *
	 * @param dbName     数据库名
	 * @param tableName 表名
	 * @param dbType     数据库类型
	 * @return sql 字符串
	 */
	String getCreateSql(String dbName, String tableName, String dbType);

	/**
	 * 生成sql 全部
	 *
	 * @param dbName     数据库名
	 * @param tableNames 表名
	 * @return map 类型和sql映射map
	 */
	Map<String, String> getAllCreateSql(String dbName, String tableNames);

	/**
	 * 生成sql 并将对应实现写入到指定目录
	 *
	 * @param dbName     数据库名
	 * @param tableNames 表名
	 * @param dirPath    指定目录
	 * @param isCover    是否覆盖 默认不覆盖，若存在则跳过 并给出日志
	 */
	void generateWriteDirSql(String dbName, String tableNames, String dirPath, Boolean isCover);
}
