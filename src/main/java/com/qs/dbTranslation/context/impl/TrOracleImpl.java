package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.*;

/**
 * oracle 实现
 *
 * @author qs
 */
public class TrOracleImpl extends TrDefaultImpl {

	@Override
	public DbConfigModel dbConfig() {
		DbConfigModel configModel = new DbConfigModel();
		configModel.setPrimaryIndexFront(false);
		configModel.setShowNull(false);
		configModel.setTableLengthLimit(true);
		return configModel;
	}

	@Override
	public Map<String, IFiledConfigModel> getTypeConfigMap() {
		Map<String, IFiledConfigModel> map = new HashMap<>();
		IFiledConfigModel number = new IFiledConfigModel("number");
		IFiledConfigModel nvarchar2 = new IFiledConfigModel("nvarchar2");
		IFiledConfigModel date = new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel time = new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel timestamp = new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel blob = new IFiledConfigModel("blob");
		map.put("int", number);
		map.put("smallint", number);
		map.put("varchar", nvarchar2);
		map.put("datetime", date);
		map.put("float", number);
		map.put("double", number);
		map.put("decimal", number);
		map.put("text", new IFiledConfigModel("nvarchar2", COLUMN_VAL_NO_HAVE));
		map.put("date", date);
		map.put("time", time);
		map.put("timestamp", timestamp);
		map.put("boolean", number);
		map.put("blob", blob);
		map.put("longblob", blob);
		map.put("tinyblob", blob);
		map.put("mediumblob", blob);
		return map;
	}
}