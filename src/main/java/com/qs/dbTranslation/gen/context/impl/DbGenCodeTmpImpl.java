package com.qs.dbTranslation.gen.context.impl;

import com.qs.dbTranslation.gen.context.DbGenCodeApi;

public class DbGenCodeTmpImpl implements DbGenCodeApi {
	/**
	 * 默认 路径在 resources
	 */
	@Override
	public String templatePath() {
		return "beetl/template/tmp";
	}

}
