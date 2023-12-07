package com.qs.dbTranslation.context;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.constant.DbTrTypeConstant;
import com.qs.dbTranslation.context.impl.TrDb2Impl;
import com.qs.dbTranslation.context.impl.TrDmImpl;
import com.qs.dbTranslation.context.impl.TrGBaseImpl;
import com.qs.dbTranslation.context.impl.TrHighGoImpl;
import com.qs.dbTranslation.context.impl.TrOracleImpl;

/**
 * db转换策略控制
 * 
 * @author qs 
 */
public class DbTrContext {

	private static final Map<String, DbTrStrategyApi> map = new HashMap<>();

	static {
		map.put(DbTrTypeConstant.ORACLE, new TrOracleImpl());
		map.put(DbTrTypeConstant.DB2, new TrDb2Impl());
		map.put(DbTrTypeConstant.DM, new TrDmImpl());
		map.put(DbTrTypeConstant.GBASE, new TrGBaseImpl());
		map.put(DbTrTypeConstant.HIGHGO, new TrHighGoImpl());
	}

	public DbTrContext() {
	}

	/**
	 * 获取策略
	 */
	public static DbTrStrategyApi dbTrStrategy(String dbType) {
		return map.get(dbType);
	}

	public static Map<String, DbTrStrategyApi> getMap() {
		return map;
	}
}