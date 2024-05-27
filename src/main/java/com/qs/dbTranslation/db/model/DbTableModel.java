package com.qs.dbTranslation.db.model;

import java.util.List;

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

	/**
	 * 列信息
	 */
	private List<DbColumnInfoModel> columns;

	/**
	 * 外键信息
	 */
	private List<DbForeignKeyModel> foreignKeys;

	/**
	 * 索引信息
	 */
	private List<DbIndexModel> indexes;

}
