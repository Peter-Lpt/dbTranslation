package com.qs.dbTranslation.context.db.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.context.db.TrAbstractApi;
import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * KingBase 实现
 *
 * @author qs
 */
public class TrKingBaseImpl extends TrAbstractApi {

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
		map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
		map.put("smallint", new IFiledConfigModel("decimal"));
		map.put("tinyint", new IFiledConfigModel("smallint"));
		map.put("mediumint", new IFiledConfigModel("int"));
		map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
		map.put("datetime", new IFiledConfigModel("timestamp"));
		return map;
	}
}
