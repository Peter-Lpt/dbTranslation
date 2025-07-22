package com.qs.db.translation.db.constant;

/**
 * db转换表类型常量
 *
 * @author qs
 */
public interface DbTrTypeConstant {

    String ORACLE = "oracle";

    String DB2 = "db2";

    String DM = "dm";

    String GBASE = "gbase";

    String HIGHGO = "highgo";

    String INFORMIX = "informix";

    String KINGBASE = "kingbase";

    String MYSQL = "mysql";

    String OSCAR = "oscar";

    String POSTGRESQL = "postgresql";

    String SQLSERVER = "sqlserver";

    String SYBASE = "sybase";

    /**
     * 字段长度无需处理
     */
    Integer COLUMN_VAL_NOTHING = 0;

    /**
     * 字段长度无值
     */
    Integer COLUMN_VAL_NO_HAVE = 1;

    /**
     * 操作 修改
     */
    String OPT_MODIFY = "MODIFY";

    /**
     * 操作 添加
     */
    String OPT_ADD = "ADD";

}