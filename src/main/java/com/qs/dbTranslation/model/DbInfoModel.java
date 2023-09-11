package com.qs.dbTranslation.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据信息model
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbInfoModel {

	/**
	 * 列名
	 */
	private String columnName;

	/**
	 * 是否为空
	 */
	private Boolean isNullable;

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

}
