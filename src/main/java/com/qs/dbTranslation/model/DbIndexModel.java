package com.qs.dbTranslation.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <pre>
 * 获取MySQL数据库中表的索引信息，可以使用以下SQL查询语句：
 * sql
 * 		SHOW INDEX FROM dbName.tableName;
 * 将上述语句中的 table_name 替换为你要查询索引信息的具体表名即可。执行该SQL语句后，将返回包含以下列的结果集：
 *
 * 		Table: 表名
 * 		Non_unique: 索引是否是唯一索引，0表示唯一索引，1表示非唯一索引
 * 		Key_name: 索引的名称
 * 		Seq_in_index: 索引中的列顺序（在复合索引中有多个列时会有序号）
 * 		Column_name: 索引中的列名
 * 		Collation: 列排序规则
 * 		Cardinality: 索引的基数（不同值的数量）
 * 		Sub_part: 索引的子部分长度（如果索引是部分索引）
 * 		Packed: 索引的打包方式（如果索引被打包）
 * 		Null: 列是否允许为空，YES表示允许，NO表示不允许
 * 		Index_type: 索引类型（BTREE、FULLTEXT等）
 * 		Comment: 索引的注释
 * 		例如，可以提取 Key_name 列以获取索引名称，或者根据 Non_unique 列判断索引是否是唯一索引。
 * </pre>
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbIndexModel {

	private String table;

	private Integer nonUnique;

	private String keyName;

	private Integer seqInIndex;

	private String columnName;

	private String indexType;

}
