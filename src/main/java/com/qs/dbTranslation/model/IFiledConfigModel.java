package com.qs.dbTranslation.model;

import lombok.Data;

/**
 * 字段配置model
 *
 * @author qs
 */
@Data
public class IFiledConfigModel {

	private String type;

	/**
	 * DbTrTypeConstant 常量
	 */
	private Integer typeVal;

	/**
	 * 是否是有精度的 即 存在 (1,2) 等数据
	 */
	private boolean isPrecision = false;

	/**
	 * 是否忽略精度 即 当 isPrecision 为 true 时判断 第二个是否为空，为空则忽略。
	 */
	private boolean isIgnorePrecis = false;

	public IFiledConfigModel(String type) {
		this.type = type;
	}

	public IFiledConfigModel(String type, Integer typeVal) {
		this.type = type;
		this.typeVal = typeVal;
	}

	public IFiledConfigModel(String type, Integer typeVal, boolean isPrecision) {
		this.type = type;
		this.typeVal = typeVal;
		this.isPrecision = isPrecision;
	}

	public IFiledConfigModel(String type, Integer typeVal, boolean isPrecision, boolean isIgnorePrecis) {
		this.type = type;
		this.typeVal = typeVal;
		this.isPrecision = isPrecision;
		this.isIgnorePrecis = isIgnorePrecis;
	}
}
