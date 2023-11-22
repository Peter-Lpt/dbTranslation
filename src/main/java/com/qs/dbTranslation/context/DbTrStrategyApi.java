package com.qs.dbTranslation.context;

import com.alibaba.fastjson.JSONObject;

/**
 * 数据转换api类
 *
 * @author qs
 */
public interface DbTrStrategyApi {

	/**
	 * 导出到文件目录下
	 *
	 * @param path 目标文件目录
	 */
	void export(String path);

	/**
	 * 导出str
	 *
	 * @return 需要输出的字符串
	 */
	String exportStr(JSONObject tableInfo);

}