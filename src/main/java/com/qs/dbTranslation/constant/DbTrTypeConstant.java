package com.qs.dbTranslation.constant;

/**
 * db转换表类型常量
 * 
 * @author qs 
 */
public interface DbTrTypeConstant {

	String ORACLE = "oracle";

	/**
	 * 字段长度无需处理
	 */
	Integer COLUMN_VAL_NOTHING = 0;

	/**
	 * 字段长度无值
	 */
	Integer COLUMN_VAL_NO_HAVE = 1;

}