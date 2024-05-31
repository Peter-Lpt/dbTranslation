package com.qs.dbTranslation.db.context;

import java.util.LinkedHashMap;
import java.util.Map;

import com.qs.dbTranslation.db.constant.DbTrTypeConstant;
import com.qs.dbTranslation.db.context.impl.TrDb2Impl;
import com.qs.dbTranslation.db.context.impl.TrDmImpl;
import com.qs.dbTranslation.db.context.impl.TrGBaseImpl;
import com.qs.dbTranslation.db.context.impl.TrHighGoImpl;
import com.qs.dbTranslation.db.context.impl.TrInformixImpl;
import com.qs.dbTranslation.db.context.impl.TrKingBaseImpl;
import com.qs.dbTranslation.db.context.impl.TrOracleImpl;
import com.qs.dbTranslation.db.context.impl.TrOscarImpl;
import com.qs.dbTranslation.db.context.impl.TrPostgresqlImpl;
import com.qs.dbTranslation.db.context.impl.TrSqlserverImpl;
import com.qs.dbTranslation.db.context.impl.TrSybaseImpl;

/**
 * db转换策略控制
 *
 * @author qs
 */
public class DbTrContext {

	private static final Map<String, DbTrStrategyApi> MAP = new LinkedHashMap<>();

	static {
		MAP.put(DbTrTypeConstant.DB2, new TrDb2Impl());
		MAP.put(DbTrTypeConstant.DM, new TrDmImpl());
		MAP.put(DbTrTypeConstant.GBASE, new TrGBaseImpl());
		MAP.put(DbTrTypeConstant.HIGHGO, new TrHighGoImpl());
		MAP.put(DbTrTypeConstant.INFORMIX, new TrInformixImpl());
		MAP.put(DbTrTypeConstant.KINGBASE, new TrKingBaseImpl());
		MAP.put(DbTrTypeConstant.MYSQL, null);
		MAP.put(DbTrTypeConstant.ORACLE, new TrOracleImpl());
		MAP.put(DbTrTypeConstant.OSCAR, new TrOscarImpl());
		MAP.put(DbTrTypeConstant.POSTGRESQL, new TrPostgresqlImpl());
		MAP.put(DbTrTypeConstant.SQLSERVER, new TrSqlserverImpl());
		MAP.put(DbTrTypeConstant.SYBASE, new TrSybaseImpl());
	}

	public DbTrContext() {
	}

	/**
	 * 获取策略
	 */
	public static DbTrStrategyApi dbTrStrategy(String dbType) {
		return MAP.get(dbType);
	}

	public static Map<String, DbTrStrategyApi> getMap() {
		return MAP;
	}

	/**
	 * 获取对应数据库类型的api
	 */
	public static DbTrStrategyApi getStrategyApi(String dbType) {
		return MAP.get(MAP.keySet().stream().filter(item -> item.equalsIgnoreCase(dbType)).findFirst().orElse(null));
	}
}