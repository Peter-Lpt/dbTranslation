package com.qs.db.translation.db.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * db tr sql 响应
 *
 * @author qs
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DbTrSqlResponse implements Serializable {

    private static final long serialVersionUID = -3366230394281199110L;

    /**
     * 数据库名称
     */
    private String dbName;

    /**
     * sql
     */
    private String sql;

}
