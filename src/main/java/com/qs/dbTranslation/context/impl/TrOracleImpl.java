package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.model.config.DbConfigModel;

/**
 * oracle 实现
 *
 * @author qs
 */
public class TrOracleImpl extends TrDefaultImpl {

	/**
	 * 映射map mysql与oracle类型映射
	 */
	private static final Map<String, String> MAP = new HashMap<>();

	static {
		MAP.put("INT", "number");
		MAP.put("varchar", "varchar2");
		MAP.put("datetime", "date");
		MAP.put("float", "number(10, 2)");
		MAP.put("double", "number(18, 2)");
		MAP.put("decimal", "number(19, 2)");
		MAP.put("text", "clob");
		MAP.put("date", "date");
		MAP.put("time", "time");
		MAP.put("timestamp", "timestamp");
		MAP.put("boolean", "number(1)");
		MAP.put("blob", "blob");
		MAP.put("longblob", "blob");
		MAP.put("tinyblob", "blob");
		MAP.put("mediumblob", "blob");
	}

	@Override
	public Map<String, String> initGetMap() {
		return MAP;
	}

	@Override
	public DbConfigModel dbConfig() {
		DbConfigModel configModel = new DbConfigModel();
		configModel.setPrimaryIndexFront(false);
		configModel.setShowNull(false);
		configModel.setTableLengthLimit(true);
		return configModel;
	}
}