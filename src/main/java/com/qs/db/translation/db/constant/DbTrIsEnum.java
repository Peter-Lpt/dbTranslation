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
    YES("YES", "是"),

    /**
     * 否
     */
    NO("NO", "否");

    DbTrIsEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private final String code;
    private final String msg;

    public static Boolean trFlag(String flag) {
        return NO.code.equals(flag);
    }
}
