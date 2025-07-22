package com.qs.db.translation.db.constant;

import lombok.AllArgsConstructor;

/**
 * 文件写入模式枚举
 *
 * @author qs
 */
@AllArgsConstructor
public enum DbTrWriteModeEnum {
    /**
     * 覆盖
     */
    COVER("cover", "覆盖"),

    /**
     * 追加
     */
    ADD("add", "追加"),

    /**
     * 跳过
     */
    SKIP("skip", "跳过"),

    ;

    private String code;

    private String name;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static DbTrWriteModeEnum getInstants(String code) {
        if (COVER.code.equals(code)) {
            return COVER;
        } else if (ADD.code.equals(code)) {
            return ADD;
        } else {
            return SKIP;
        }
    }
}
