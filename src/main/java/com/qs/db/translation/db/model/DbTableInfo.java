package com.qs.db.translation.db.model;

import lombok.*;

import java.util.List;

/**
 * 表信息model
 *
 * @author qs
 */
@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class DbTableInfo {

    /**
     * 列信息
     */
    private List<DbColumnInfoModel> columnInfo;

    /**
     * 索引信息
     */
    private List<DbIndexModel> indexModels;

    /**
     * 表注释
     */
    private String tableComment;
}
