package com.qs.dbTranslation.db.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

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
