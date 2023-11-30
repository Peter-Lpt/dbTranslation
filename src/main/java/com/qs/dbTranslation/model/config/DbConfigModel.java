package com.qs.dbTranslation.model.config;

import java.util.Map;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Db 配置model，用于各种实现的配置
 *
 * @author qs
 */
@Data
@EqualsAndHashCode
public class DbConfigModel {

	/**
	 * 类型映射
	 */
	private Map<String, String> typeMapper;

	/**
	 * 类型数值映射 存储固定值 或判断相同，获取判断是否需要存在
	 * <pre>
	 *     = 0 与配置相同 COLUMN_VAL_NOTHING
	 *     = 1 不需要配置 COLUMN_VAL_NO_HAVE
	 * </pre>
	 */
	private Map<String, Integer> typeValMapper;

	/**
	 * 索引是否亲职
	 */
	private boolean isPrimaryIndexFront = false;

	/**
	 * 是否显示default null
	 */
	private boolean isShowNull = false;

	/**
	 * 表名长度是否存在限制
	 */
	private boolean isTableLengthLimit = false;
}
