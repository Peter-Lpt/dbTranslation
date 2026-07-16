package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * db2 实现
 *
 * @author qs
 */
public class TrDb2Impl extends TrAbstractApi {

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
        return "SET DATA TYPE ";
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
        IFiledConfigModel smallint = new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel blob = new IFiledConfigModel("blob", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel clob = new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("integer", COLUMN_VAL_NO_HAVE));
        map.put("tinyint", smallint);
        map.put("smallint", smallint);
        map.put("mediumint", smallint);
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", new IFiledConfigModel("real"));
        map.put("double", new IFiledConfigModel("double"));
        map.put("decimal", new IFiledConfigModel("decimal"));
        map.put("char", new IFiledConfigModel("char"));
        map.put("varchar", new IFiledConfigModel("varchar"));
        map.put("text", clob);
        map.put("mediumtext", clob);
        map.put("longtext", clob);
        map.put("date", new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE));
        map.put("time", new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE));
        map.put("datetime", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
        map.put("timestamp", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
        map.put("boolean", smallint);
        map.put("blob", blob);
        map.put("tinyblob", blob);
        map.put("mediumblob", blob);
        map.put("longblob", blob);
        return map;
    }
}
