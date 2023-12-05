package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

import static com.qs.dbTranslation.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * oracle 实现
 *
 * @author qs
 */
public class TrOracleImpl extends TrDefaultImpl {

	@Override
	public Map<String, String> getTypeMapper() {
		Map<String, String> typeMapper = new HashMap<>();
		typeMapper.put("int", "number");
		typeMapper.put("smallint", "number");
		typeMapper.put("varchar", "nvarchar2");
		typeMapper.put("datetime", "date");
		typeMapper.put("float", "number");
		typeMapper.put("double", "number");
		typeMapper.put("decimal", "number");
		typeMapper.put("text", "nvarchar2");
		typeMapper.put("date", "date");
		typeMapper.put("time", "time");
		typeMapper.put("timestamp", "timestamp");
		typeMapper.put("boolean", "number");
		typeMapper.put("blob", "blob");
		typeMapper.put("longblob", "blob");
		typeMapper.put("tinyblob", "blob");
		typeMapper.put("mediumblob", "blob");
		return typeMapper;
	}

	@Override
	public Map<String, Integer> getTypeValMapper() {
		Map<String, Integer> typeValMapper = new HashMap<>();
		typeValMapper.put("text", COLUMN_VAL_NO_HAVE);
		typeValMapper.put("date", COLUMN_VAL_NO_HAVE);
		typeValMapper.put("time", COLUMN_VAL_NO_HAVE);
		typeValMapper.put("timestamp", COLUMN_VAL_NO_HAVE);
		return typeValMapper;
	}

	@Override
	public DbConfigModel dbConfig() {
		DbConfigModel configModel = new DbConfigModel();
		configModel.setTypeMapper(getTypeMapper());
		configModel.setPrimaryIndexFront(false);
		configModel.setShowNull(false);
		configModel.setTableLengthLimit(true);
		return configModel;
	}

	@Override
	public Map<String, IFiledConfigModel> getTypeConfigMap() {
		Map<String, IFiledConfigModel> typeConfigMap = new HashMap<>();
		IFiledConfigModel number = new IFiledConfigModel("number");
		IFiledConfigModel nvarchar2 = new IFiledConfigModel("nvarchar2");
		IFiledConfigModel date = new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel time = new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel timestamp = new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE);
		IFiledConfigModel blob = new IFiledConfigModel("blob");
		typeConfigMap.put("int", number);
		typeConfigMap.put("smallint", number);
		typeConfigMap.put("varchar", nvarchar2);
		typeConfigMap.put("datetime", date);
		typeConfigMap.put("float", number);
		typeConfigMap.put("double", number);
		typeConfigMap.put("decimal", number);
		typeConfigMap.put("text", new IFiledConfigModel("nvarchar2", COLUMN_VAL_NO_HAVE));
		typeConfigMap.put("date", date);
		typeConfigMap.put("time", time);
		typeConfigMap.put("timestamp", timestamp);
		typeConfigMap.put("boolean", number);
		typeConfigMap.put("blob", blob);
		typeConfigMap.put("longblob", blob);
		typeConfigMap.put("tinyblob", blob);
		typeConfigMap.put("mediumblob", blob);
		return typeConfigMap;
	}
}