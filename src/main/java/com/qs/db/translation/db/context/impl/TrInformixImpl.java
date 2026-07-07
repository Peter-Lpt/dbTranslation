package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * Informix 实现
 *
 * @author qs
 */
public class TrInformixImpl extends TrAbstractApi {

    @Override
    public DbConfigModel dbConfig() {
        DbConfigModel configModel = new DbConfigModel();
        configModel.setPrimaryIndexFront(true);
        configModel.setShowNull(false);
        return configModel;
    }

    @Override
    public Map<String, IFiledConfigModel> getTypeConfigMap() {
        Map<String, IFiledConfigModel> map = new HashMap<>();
        map.put("int", new IFiledConfigModel("integer"));
        map.put("tinyint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("decimal"));
        map.put("mediumint", new IFiledConfigModel("integer"));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", null);
        map.put("double", new IFiledConfigModel("float"));
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", null);
        map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
        map.put("mediumtext", new IFiledConfigModel("lvarchar"));
        map.put("longtext", new IFiledConfigModel("lvarchar"));
        map.put("date", null);
        map.put("time", new IFiledConfigModel("datetime"));
        map.put("datetime", null);
        map.put("timestamp", new IFiledConfigModel("datetime"));
        map.put("boolean", null);
        map.put("blob", new IFiledConfigModel("byte"));
        map.put("tinyblob", new IFiledConfigModel("byte"));
        map.put("mediumblob", new IFiledConfigModel("byte"));
        map.put("longblob", new IFiledConfigModel("byte"));
        return map;
    }
}
