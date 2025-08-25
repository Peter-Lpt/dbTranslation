package com.qs.db.translation.db.context;

import com.qs.db.translation.db.constant.DbTrTypeConstant;
import com.qs.db.translation.db.context.impl.*;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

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
        MAP.put(DbTrTypeConstant.MYSQL, new TrMySqlImpl());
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

    public static Set<String> getDbTypes() {
        return MAP.keySet();
    }

    /**
     * 获取对应数据库类型的api
     */
    public static DbTrStrategyApi getStrategyApi(String dbType) {
        return MAP.get(MAP.keySet().stream().filter(item -> item.equalsIgnoreCase(dbType)).findFirst().orElse(null));
    }
}