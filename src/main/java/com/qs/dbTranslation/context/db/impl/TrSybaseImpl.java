package com.qs.dbTranslation.context.db.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.context.db.TrAbstractApi;
import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * sybase 实现
 *
 * @author qs
 */
public class TrSybaseImpl extends TrAbstractApi {

	@Override
	public DbConfigModel dbConfig() {
		DbConfigModel configModel = new DbConfigModel();
		configModel.setPrimaryIndexFront(false);
		configModel.setShowNull(true);
		configModel.setTableLengthLimit(false);
		return configModel;
	}

	@Override
	public Map<String, IFiledConfigModel> getTypeConfigMap() {
		Map<String, IFiledConfigModel> map = new HashMap<>();
		map.put("int", null);
		map.put("tinyint", null);
		map.put("smallint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
		map.put("mediumint", new IFiledConfigModel("int"));
		map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
		map.put("float", null);
		map.put("double", null);
		map.put("decimal", new IFiledConfigModel("numeric"));
		map.put("char", null);
		map.put("varchar", new IFiledConfigModel("nvarchar"));
		map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
		map.put("mediumtext", new IFiledConfigModel("text"));
		map.put("longtext", new IFiledConfigModel("text"));
		map.put("date", null);
		map.put("time", null);
		map.put("datetime", null);
		map.put("timestamp", new IFiledConfigModel("datetime"));
		map.put("boolean", new IFiledConfigModel("tinyint"));
		map.put("blob", new IFiledConfigModel("image"));
		map.put("tinyblob", new IFiledConfigModel("image"));
		map.put("mediumblob", new IFiledConfigModel("image"));
		map.put("longblob", new IFiledConfigModel("image"));
		return map;
	}
}
