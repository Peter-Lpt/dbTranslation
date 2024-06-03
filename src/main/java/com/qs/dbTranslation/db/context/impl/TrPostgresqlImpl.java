package com.qs.dbTranslation.db.context.impl;

import com.qs.dbTranslation.db.context.TrAbstractApi;
import com.qs.dbTranslation.db.model.IFiledConfigModel;
import com.qs.dbTranslation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.dbTranslation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * postgresql 实现
 *
 * @author qs
 */
public class TrPostgresqlImpl extends TrAbstractApi {

    @Override
    public DbConfigModel dbConfig() {
        DbConfigModel configModel = new DbConfigModel();
        configModel.setPrimaryIndexFront(false);
        configModel.setShowNull(false);
        return configModel;
    }

    @Override
    public Map<String, IFiledConfigModel> getTypeConfigMap() {
        Map<String, IFiledConfigModel> map = new HashMap<>();
        map.put("int", new IFiledConfigModel("decimal"));
        map.put("tinyint", new IFiledConfigModel("smallint"));
        map.put("smallint", new IFiledConfigModel("decimal"));
        map.put("mediumint", new IFiledConfigModel("integer", COLUMN_VAL_NO_HAVE));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", new IFiledConfigModel("real"));
        map.put("double", new IFiledConfigModel("double precision"));
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", null);
        map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
        map.put("mediumtext", new IFiledConfigModel("text"));
        map.put("longtext", new IFiledConfigModel("text"));
        map.put("date", null);
        map.put("time", null);
        map.put("datetime", new IFiledConfigModel("timestamp"));
        map.put("timestamp", null);
        map.put("boolean", new IFiledConfigModel("tinyint"));
        map.put("blob", new IFiledConfigModel("bytea"));
        map.put("tinyblob", new IFiledConfigModel("bytea"));
        map.put("mediumblob", new IFiledConfigModel("bytea"));
        map.put("longblob", new IFiledConfigModel("bytea"));
        return map;
    }
}
