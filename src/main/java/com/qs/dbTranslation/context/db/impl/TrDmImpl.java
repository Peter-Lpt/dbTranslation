package com.qs.dbTranslation.context.db.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.context.db.TrAbstractApi;
import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * dm 实现
 *
 * @author qs
 */
public class TrDmImpl extends TrAbstractApi {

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
		IFiledConfigModel clob = new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE);
		map.put("smallint", new IFiledConfigModel("number"));
		map.put("text", clob);
		map.put("mediumtext", clob);
		map.put("longtext", clob);
		map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
		map.put("date", new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE));
		map.put("time", new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE));
		map.put("datetime", new IFiledConfigModel("datetime", COLUMN_VAL_NO_HAVE));
		map.put("timestamp", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
		return map;
	}
}