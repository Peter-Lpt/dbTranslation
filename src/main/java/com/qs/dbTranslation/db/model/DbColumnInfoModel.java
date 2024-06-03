package com.qs.dbTranslation.db.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 数据信息model
 *
 * @author qs
 */
@Data
@ToString
@EqualsAndHashCode
public class DbColumnInfoModel {

    /**
     * 表名
     */
    private String tableName;

    /**
     * 列名
     */
    private String columnName;

    /**
     * 是否为空 YES/NO
     */
    private String isNullable;

    /**
     * 默认值
     */
    private Boolean defaultValue;

    /**
     * 数据类型
     */
    private String dataType;

    /**
     * 数据长度
     */
    private Integer dataLength;

    /**
     * 列描述
     */
    private String columnComment;

    /**
     * 位置 （start：1）
     */
    private Integer ordinalPosition;

    /**
     * 字段类型 包含长度
     */
    private String columnType;

}
