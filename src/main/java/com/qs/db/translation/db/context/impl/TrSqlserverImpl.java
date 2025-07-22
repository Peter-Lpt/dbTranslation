package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * sqlserver 实现
 *
 * @author qs
 */
public class TrSqlserverImpl extends TrAbstractApi {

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
        IFiledConfigModel nvarcharMax = new IFiledConfigModel("nvarchar(MAX)", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("int", COLUMN_VAL_NO_HAVE));
        map.put("tinyint", new IFiledConfigModel("tinyint", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("mediumint", new IFiledConfigModel("int", COLUMN_VAL_NO_HAVE));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", null);
        map.put("double", null);
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", new IFiledConfigModel("nvarchar"));
        map.put("text", nvarcharMax);
        map.put("mediumtext", nvarcharMax);
        map.put("longtext", nvarcharMax);
        map.put("date", null);
        map.put("time", null);
        map.put("datetime", null);
        map.put("timestamp", new IFiledConfigModel("datetime"));
        map.put("boolean", new IFiledConfigModel("bit"));
        map.put("blob", new IFiledConfigModel("varbinary"));
        map.put("tinyblob", new IFiledConfigModel("varbinary"));
        map.put("mediumblob", new IFiledConfigModel("varbinary"));
        map.put("longblob", new IFiledConfigModel("varbinary"));
        return map;
    }
}
