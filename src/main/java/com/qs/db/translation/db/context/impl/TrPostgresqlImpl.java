package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * postgresql 实现
 *
 * @author qs
 */
public class TrPostgresqlImpl extends TrAbstractApi {

    @Override
    public boolean isSupportAlterInLine() {
        return false;
    }

    @Override
    protected String getModifyKeyword() {
        return "ALTER COLUMN";
    }

    @Override
    protected String getAlterTypeKeyword() {
        return "TYPE ";
    }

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
        IFiledConfigModel text = new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel bytea = new IFiledConfigModel("bytea", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("integer", COLUMN_VAL_NO_HAVE));
        map.put("tinyint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("mediumint", new IFiledConfigModel("integer", COLUMN_VAL_NO_HAVE));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", new IFiledConfigModel("real"));
        map.put("double", new IFiledConfigModel("double precision"));
        map.put("decimal", new IFiledConfigModel("decimal"));
        map.put("char", new IFiledConfigModel("char"));
        map.put("varchar", new IFiledConfigModel("varchar"));
        map.put("text", text);
        map.put("mediumtext", text);
        map.put("longtext", text);
        map.put("date", new IFiledConfigModel("date"));
        map.put("time", new IFiledConfigModel("time"));
        map.put("datetime", new IFiledConfigModel("timestamp"));
        map.put("timestamp", new IFiledConfigModel("timestamp"));
        map.put("boolean", new IFiledConfigModel("boolean"));
        map.put("blob", bytea);
        map.put("tinyblob", bytea);
        map.put("mediumblob", bytea);
        map.put("longblob", bytea);
        return map;
    }
}
