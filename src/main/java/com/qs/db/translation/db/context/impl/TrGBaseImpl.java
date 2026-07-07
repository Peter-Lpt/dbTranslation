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
        IFiledConfigModel blob = new IFiledConfigModel("blob", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("integer"));
        map.put("tinyint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("mediumint", new IFiledConfigModel("int"));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", new IFiledConfigModel("float"));
        map.put("double", new IFiledConfigModel("double"));
        map.put("decimal", new IFiledConfigModel("decimal"));
        map.put("char", new IFiledConfigModel("char"));
        map.put("varchar", new IFiledConfigModel("varchar"));
        map.put("text", text);
        map.put("mediumtext", clob);
        map.put("longtext", clob);
        map.put("date", date);
        map.put("time", new IFiledConfigModel("time"));
        map.put("datetime", new IFiledConfigModel("timestamp"));
        map.put("timestamp", new IFiledConfigModel("timestamp"));
        map.put("boolean", new IFiledConfigModel("tinyint"));
        map.put("blob", blob);
        map.put("tinyblob", blob);
        map.put("mediumblob", blob);
        map.put("longblob", blob);
        return map;
    }
}
