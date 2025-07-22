package com.qs.db.translation.db.constant;

import lombok.AllArgsConstructor;

/**
 * db转换表类型枚举
 *
 * @author qs
 */
@AllArgsConstructor
public enum DbTrTypeEnum {

    /**
     * oracle
     */
    ORACLE("oracle"),

    /**
     * db2
     */
    DB2("db2"),

    /**
     * dm
     */
    DM("dm"),

    /**
     * gbase
     */
    GBASE("gbase"),

    /**
     * highgo
     */
    HIGHGO("highgo"),

    /**
     * informix
     */
    INFORMIX("informix"),

    /**
     * kingbase
     */
    KINGBASE("kingbase"),

    /**
     * oscar
     */
    OSCAR("oscar"),

    /**
     * postgresql
     */
    POSTGRESQL("postgresql"),

    /**
     * sqlserver
     */
    SQLSERVER("sqlserver"),

    /**
     * sybase
     */
    SYBASE("sybase"),
    ;

    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
