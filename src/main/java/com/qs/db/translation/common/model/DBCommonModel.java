package com.qs.db.translation.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Data
@EqualsAndHashCode
@AllArgsConstructor
public class DBCommonModel implements Serializable {

    private static final long serialVersionUID = 4996088871427858988L;
    /**
     * 数据库
     */
    private String dbName;

    /**
     * 编码
     */
    private String encode;

}
