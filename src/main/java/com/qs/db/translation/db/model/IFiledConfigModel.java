package com.qs.db.translation.db.model;

import lombok.Data;

/**
 * 字段配置model
 *
 * @author qs
 */
@Data
public class IFiledConfigModel {

    private String type;

    /**
     * DbTrTypeConstant 常量
     */
    private Integer typeVal;

    /**
     * 是否忽略精度
     */
    private boolean isIgnorePrecis = false;

    public IFiledConfigModel(String type) {
        this.type = type;
    }

    public IFiledConfigModel(String type, Integer typeVal) {
        this.type = type;
        this.typeVal = typeVal;
    }

    public IFiledConfigModel(String type, Integer typeVal, boolean isPrecision, boolean isIgnorePrecis) {
        this.type = type;
        this.typeVal = typeVal;
        this.isIgnorePrecis = isIgnorePrecis;
    }
}
