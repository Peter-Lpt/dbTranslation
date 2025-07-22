package com.qs.db.translation.db.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <pre>
 * 获取MySQL数据库中表的索引信息，可以使用以下SQL查询语句：
 * sql
 * 		SELECT * FROM information_schema.statistics WHERE table_schema = 'dbName' AND TABLE_NAME = 'tableName';
 * 将上述语句中的 table_name 替换为你要查询索引信息的具体表名即可。执行该SQL语句后，将返回包含以下列的结果集：
 *
 * 		tableName: 表名
 * 		nonUnique: 索引是否是唯一索引，0表示唯一索引，1表示非唯一索引
 * 		indexName: 索引的名称
 * 		seqInIndex: 索引中的列顺序（在复合索引中有多个列时会有序号）
 * 		columnName: 索引中的列名
 * 		collation: 列排序规则
 * 		cardinality: 索引的基数（不同值的数量）
 * 		subPart: 索引的子部分长度（如果索引是部分索引）
 * 		packed: 索引的打包方式（如果索引被打包）
 * 		nullable: 列是否允许为空，YES表示允许，NO表示不允许
 * 		comment: 索引的注释
 * 		例如，可以提取 indexName 列以获取索引名称，或者根据 nonUnique 列判断索引是否是唯一索引。
 * </pre>
 *
 * @author qs
 */
@Data
@ToString
@EqualsAndHashCode
public class DbIndexModel {

    private String tableName;

    private Integer nonUnique;

    private String indexName;

    private Integer seqInIndex;

    private String columnName;

    private String nullable;

}
