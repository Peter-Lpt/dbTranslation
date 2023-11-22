package com.qs.dbTranslation.context;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.constant.DbTrTypeConstant;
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
	}

	public DbTrContext() {
	}

	/**
	 * 获取策略
	 */
	public static DbTrStrategyApi dbTrStrategy(String dbType) {
		return map.get(dbType);
	}
}