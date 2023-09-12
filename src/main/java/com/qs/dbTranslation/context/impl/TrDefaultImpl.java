package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.context.DbTrStrategyApi;

/**
 * 转换默认实现
 *
 * @author qs
 */
public abstract class TrDefaultImpl implements DbTrStrategyApi {

	/**
	 * 映射map mysql与oracle类型映射
	 */
	private static Map<String, String> map = new HashMap<>();

	/**
	 * 值是否存在映射
	 */
	private static Map<String, Boolean> valFlagMap = new HashMap<>();

	static {
		map.put("INT", "number");
		map.put("varchar", "varchar2");
		map.put("datetime", "date");
		map.put("float", "number(10, 2)");
		map.put("double", "number(18, 2)");
		map.put("decimal", "number(19, 2)");
		map.put("text", "clob");
		map.put("date", "date");
		map.put("time", "time");
		map.put("timestamp", "timestamp");
		map.put("boolean", "number(1)");
		map.put("blob", "blob");
		map.put("longblob", "blob");
		map.put("tinyblob", "blob");
		map.put("mediumblob", "blob");
	}

	@Override
	public void export(String path) {

	}

	@Override
	public String exportStr() {
		return null;
	}

	/**
	 * 设置map
	 */
	public void setMap(Map<String, String> map) {
		TrDefaultImpl.map = map;
	}

}