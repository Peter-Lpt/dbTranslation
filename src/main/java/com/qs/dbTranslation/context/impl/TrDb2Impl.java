package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * db2 实现
 *
 * @author qs
 */
public class TrDb2Impl extends TrDefaultImpl {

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
		IFiledConfigModel smallint = new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel blob = new IFiledConfigModel("blob", COLUMN_VAL_NO_HAVE);
		map.put("int", new IFiledConfigModel("INTEGER"));
		map.put("tinyint", smallint);
		map.put("smallint", smallint);
		map.put("mediumint", smallint);
		map.put("bigint", new IFiledConfigModel("BIGINT"));
		map.put("varchar", new IFiledConfigModel("nvarchar"));
		map.put("float", new IFiledConfigModel("float"));
		map.put("double", new IFiledConfigModel("double"));
		map.put("decimal", new IFiledConfigModel("decimal"));
		map.put("text", new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE));
		map.put("date", new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE));
		map.put("time", new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE));
		map.put("datetime", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
		map.put("timestamp", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
		map.put("boolean", smallint);
		map.put("blob", blob);
		map.put("longblob", blob);
		map.put("tinyblob", blob);
		map.put("mediumblob", blob);
		return map;
	}
}