package com.qs.dbTranslation.context.db;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.constant.DbTrTypeConstant;
import com.qs.dbTranslation.context.db.impl.TrDb2Impl;
import com.qs.dbTranslation.context.db.impl.TrDmImpl;
import com.qs.dbTranslation.context.db.impl.TrGBaseImpl;
import com.qs.dbTranslation.context.db.impl.TrHighGoImpl;
import com.qs.dbTranslation.context.db.impl.TrInformixImpl;
import com.qs.dbTranslation.context.db.impl.TrKingBaseImpl;
import com.qs.dbTranslation.context.db.impl.TrOracleImpl;
import com.qs.dbTranslation.context.db.impl.TrOscarImpl;
import com.qs.dbTranslation.context.db.impl.TrPostgresqlImpl;
import com.qs.dbTranslation.context.db.impl.TrSqlserverImpl;
import com.qs.dbTranslation.context.db.impl.TrSybaseImpl;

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
		map.put(DbTrTypeConstant.INFORMIX, new TrInformixImpl());
		map.put(DbTrTypeConstant.KINGBASE, new TrKingBaseImpl());
		map.put(DbTrTypeConstant.OSCAR, new TrOscarImpl());
		map.put(DbTrTypeConstant.POSTGRESQL, new TrPostgresqlImpl());
		map.put(DbTrTypeConstant.SQLSERVER, new TrSqlserverImpl());
		map.put(DbTrTypeConstant.SYBASE, new TrSybaseImpl());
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