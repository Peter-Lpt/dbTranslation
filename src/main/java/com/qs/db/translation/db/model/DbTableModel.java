package com.qs.db.translation.db.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * db表 model
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbTableModel {

    /**
     * 表名
     */
    private String tableName;

    /**
     * 表描述
     */
    private String tableComment;

}
