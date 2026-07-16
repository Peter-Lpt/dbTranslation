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
    public boolean isSupportAlterInLine() {
        return false;
    }

    @Override
    protected String getModifyKeyword() {
        return "ALTER COLUMN";
    }

    @Override
    public boolean isAddWithColumn() {
        return false;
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
        IFiledConfigModel nvarcharMax = new IFiledConfigModel("nvarchar(MAX)", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel varbinaryMax = new IFiledConfigModel("varbinary(MAX)", COLUMN_VAL_NO_HAVE);
        map.put("int", new IFiledConfigModel("int", COLUMN_VAL_NO_HAVE));
        map.put("tinyint", new IFiledConfigModel("tinyint", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("smallint", COLUMN_VAL_NO_HAVE));
        map.put("mediumint", new IFiledConfigModel("int", COLUMN_VAL_NO_HAVE));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("float", new IFiledConfigModel("float"));
        map.put("double", new IFiledConfigModel("float"));
        map.put("decimal", new IFiledConfigModel("decimal"));
        map.put("char", new IFiledConfigModel("char"));
        map.put("varchar", new IFiledConfigModel("nvarchar"));
        map.put("text", nvarcharMax);
        map.put("mediumtext", nvarcharMax);
        map.put("longtext", nvarcharMax);
        map.put("date", new IFiledConfigModel("date"));
        map.put("time", new IFiledConfigModel("time"));
        map.put("datetime", new IFiledConfigModel("datetime"));
        map.put("timestamp", new IFiledConfigModel("datetime2"));
        map.put("boolean", new IFiledConfigModel("bit"));
        map.put("blob", varbinaryMax);
        map.put("tinyblob", varbinaryMax);
        map.put("mediumblob", varbinaryMax);
        map.put("longblob", varbinaryMax);
        return map;
    }
}
