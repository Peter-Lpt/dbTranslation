package com.qs.dbTranslation.db.context.impl;

import com.qs.dbTranslation.db.context.TrAbstractApi;
import com.qs.dbTranslation.db.model.IFiledConfigModel;
import com.qs.dbTranslation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.dbTranslation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * oscar 实现
 *
 * @author qs
 */
public class TrOscarImpl extends TrAbstractApi {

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
        map.put("int", null);
        map.put("tinyint", null);
        map.put("smallint", new IFiledConfigModel("decimal"));
        map.put("mediumint", new IFiledConfigModel("int"));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", null);
        map.put("double", null);
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", null);
        map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
        map.put("mediumtext", new IFiledConfigModel("text"));
        map.put("longtext", new IFiledConfigModel("text"));
        map.put("date", null);
        map.put("time", null);
        map.put("datetime", null);
        map.put("timestamp", new IFiledConfigModel("datetime"));
        map.put("boolean", new IFiledConfigModel("tinyint"));
        map.put("blob", null);
        map.put("tinyblob", new IFiledConfigModel("blob"));
        map.put("mediumblob", new IFiledConfigModel("blob"));
        map.put("longblob", new IFiledConfigModel("blob"));
        return map;
    }
}
