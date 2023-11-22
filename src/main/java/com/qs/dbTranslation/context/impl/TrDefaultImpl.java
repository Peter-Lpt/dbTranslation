package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.PostConstruct;

import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.exception.DtException;

/**
 * 转换默认实现
 *
 * @author qs
 */
public abstract class TrDefaultImpl implements DbTrStrategyApi {

	/**
	 * 映射map
	 */
	private Map<String, String> map = new HashMap<>();

	@PostConstruct
	private void setMap() throws DtException {
		map = initGetMap();
		if (map.isEmpty()) {
			throw new DtException("需要配置映射关系");
		}
	}

	@Override
	public void export(String path) {

	}

	@Override
	public String exportStr(JSONObject tableInfo) {

		return null;
	}

	/**
	 * 设置map
	 *
	 * @return 配置map
	 */
	public abstract Map<String, String> initGetMap();

}