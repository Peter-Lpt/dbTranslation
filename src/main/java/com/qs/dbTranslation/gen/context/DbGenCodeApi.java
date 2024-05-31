package com.qs.dbTranslation.gen.context;

import com.qs.dbTranslation.gen.model.DbGenConfModel;

/**
 * 生成代码 api
 *
 * @author lipt
 */
public interface DbGenCodeApi {

	/**
	 * 模板路径
	 * @return 返回模板路径
	 */
	String templatePath();

	/**
	 * 模板文件对应生成配置
	 */
	DbGenConfModel templateFileConfig();
}
