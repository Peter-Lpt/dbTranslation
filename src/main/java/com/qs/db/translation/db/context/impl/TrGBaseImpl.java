package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * GBase 实现
 *
 * @author qs
 */
public class TrGBaseImpl extends TrAbstractApi {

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
        IFiledConfigModel date = new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel clob = new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel text = new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("integer"));
        map.put("tinyint", null);
        map.put("smallint", new IFiledConfigModel("decimal"));
        map.put("mediumint", new IFiledConfigModel("int"));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", null);
        map.put("double", null);
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", null);
        map.put("text", text);
        map.put("mediumtext", clob);
        map.put("longtext", clob);
        map.put("date", date);
        map.put("time", null);
        map.put("datetime", new IFiledConfigModel("timestamp"));
        map.put("timestamp", null);
        map.put("boolean", null);
        map.put("blob", null);
        map.put("tinyblob", text);
        map.put("mediumblob", text);
        map.put("longblob", text);
        return map;
    }
}