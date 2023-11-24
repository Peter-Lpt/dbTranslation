package com.qs.dbTranslation.context;

import com.qs.dbTranslation.model.DbTableInfo;

/**
 * 数据转换api类
 *
 * @author qs
 */
public interface DbTrStrategyApi {

	/**
	 * 导出到文件目录下
	 *
	 * @param path 目标文件目录
	 */
	void export(String path);

	/**
	 * 生成创建sql
	 *
	 * @param tableName 表名称
	 * @param dbTableInfo 表数据
	 * @return 需要输出的字符串
	 */
	String getCreateSql(String tableName, DbTableInfo dbTableInfo);

}