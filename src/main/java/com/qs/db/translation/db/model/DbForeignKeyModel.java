package com.qs.db.translation.db.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * db 外键
 * <pre>
 *     sql查询外键
 *      SELECT TABLE_NAME, COLUMN_NAME, CONSTRAINT_NAME, REFERENCED_TABLE_NAME, REFERENCED_COLUMN_NAME
 * 		FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
 * 		WHERE CONSTRAINT_SCHEMA = 'dbName' AND TABLE_NAME = 'targetTable';
 * </pre>
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbForeignKeyModel {
    /**
     * 外键列名
     */
    private String columnName;

    /**
     * 关联表名
     */
    private String referencedTableName;

    /**
     * 关联列名
     */
    private String referencedColumnName;
}