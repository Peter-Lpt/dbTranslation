package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

/**
 * dm 实现
 *
 * @author qs
 */
public class TrDmImpl extends TrDefaultImpl {

	@Override
	public DbConfigModel dbConfig() {
		DbConfigModel configModel = new DbConfigModel();
		configModel.setPrimaryIndexFront(false);
		configModel.setShowNull(false);
		configModel.setTableLengthLimit(false);
		return configModel;
	}

	@Override
	public Map<String, IFiledConfigModel> getTypeConfigMap() {
		Map<String, IFiledConfigModel> map = new HashMap<>();
		return map;
	}
}