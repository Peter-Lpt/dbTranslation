package com.qs.db.translation.db.constant;

/**
 * 是否枚举
 *
 * @author qs
 */
public enum DbTrIsEnum {
    /**
     * 是
     */
    YSE("YSE", "是"),

    /**
     * 否
     */
    NO("NO", "否");

    DbTrIsEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;
    private String msg;

    public static Boolean trFlag(String flag) {
        return YSE.code.equals(flag);
    }
}
