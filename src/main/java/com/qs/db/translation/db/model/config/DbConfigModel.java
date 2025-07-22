package com.qs.db.translation.db.model.config;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Db 配置model，用于各种实现的配置
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbConfigModel {

    /**
     * 索引是否亲职
     */
    private boolean isPrimaryIndexFront = false;

    /**
     * 是否显示default null
     */
    private boolean isShowNull = false;

    /**
     * 表名长度是否存在限制
     */
    private Integer tableLengthLimit;
}
