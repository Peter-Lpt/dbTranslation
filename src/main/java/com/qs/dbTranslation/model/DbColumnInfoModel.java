package com.qs.dbTranslation.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 数据信息model
 *
 * @author qs
 */
@Data
@ToString
@EqualsAndHashCode
public class DbColumnInfoModel {

	/**
	 * 列名
	 */
	private String columnName;

	/**
	 * 是否为主键
	 */
	private Boolean isPrimaryKey;

	/**
	 * 是否为空
	 */
	private Boolean isNullable;

	/**
	 * 默认值
	 */
	private Boolean defaultValue;

	/**
	 * 数据类型
	 */
	private String dataType;

	/**
	 * 数据长度
	 */
	private Integer dataLength;

	/**
	 * 列描述
	 */
	private String columnComment;

	/**
	 * 位置 （start：1）
	 */
	private Integer ordinalPosition;

}
