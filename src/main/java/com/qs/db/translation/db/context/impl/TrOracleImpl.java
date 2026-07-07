package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.constant.DbTrConstant;
import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * oracle 实现
 *
 * @author qs
 */
public class TrOracleImpl extends TrAbstractApi {

    @Override
    public boolean isAddWithColumn() {
        return false;
    }

    @Override
    public DbConfigModel dbConfig() {
        DbConfigModel configModel = new DbConfigModel();
        configModel.setPrimaryIndexFront(false);
        configModel.setShowNull(false);
        configModel.setTableLengthLimit(DbTrConstant.LIMIT_PK);
        return configModel;
    }

    @Override
    public Map<String, IFiledConfigModel> getTypeConfigMap() {
        Map<String, IFiledConfigModel> map = new HashMap<>();
        IFiledConfigModel number = new IFiledConfigModel("number");
        IFiledConfigModel numberNoPrecis = new IFiledConfigModel("number", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel date = new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel timestamp = new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel nvarchar2 = new IFiledConfigModel("nvarchar2", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel clob = new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel blob = new IFiledConfigModel("blob");
        map.put("int", number);
        map.put("tinyint", numberNoPrecis);
        map.put("smallint", number);
        map.put("mediumint", number);
        map.put("bigint", number);
        map.put("float", number);
        map.put("double", number);
        map.put("decimal", number);
        map.put("char", new IFiledConfigModel("char"));
        map.put("varchar", new IFiledConfigModel("nvarchar2"));
        map.put("text", clob);
        map.put("mediumtext", clob);
        map.put("longtext", clob);
        map.put("date", date);
        map.put("time", date);
        map.put("datetime", date);
        map.put("timestamp", timestamp);
        map.put("boolean", number);
        map.put("blob", blob);
        map.put("tinyblob", blob);
        map.put("mediumblob", blob);
        map.put("longblob", blob);
        return map;
    }
}