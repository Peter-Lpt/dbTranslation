package com.qs.dbTranslation.db.context.impl;

import com.qs.dbTranslation.db.context.TrAbstractApi;
import com.qs.dbTranslation.db.model.IFiledConfigModel;
import com.qs.dbTranslation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.dbTranslation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * KingBase 实现
 *
 * @author qs
 */
public class TrKingBaseImpl extends TrAbstractApi {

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
        map.put("text", new IFiledConfigModel("text", COLUMN_VAL_NO_HAVE));
        map.put("smallint", new IFiledConfigModel("decimal"));
        map.put("tinyint", new IFiledConfigModel("smallint"));
        map.put("mediumint", new IFiledConfigModel("int"));
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("datetime", new IFiledConfigModel("timestamp"));
        return map;
    }
}
