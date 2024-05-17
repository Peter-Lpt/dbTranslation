package com.qs.dbTranslation.context.db;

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
	 * @return 返回二进制数据
	 */
	byte[] export();

	/**
	 * 生成创建sql
	 *
	 * @param tableName 表名称
	 * @param dbTableInfo 表数据
	 * @return 需要输出的字符串
	 */
	String getCreateSql(String tableName, DbTableInfo dbTableInfo);

}