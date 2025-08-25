package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

/**
 * oracle 实现
 *
 * @author qs
 */
public class TrMySqlImpl extends TrAbstractApi {

    @Override
    public DbConfigModel dbConfig() {
        return new DbConfigModel();
    }

    @Override
    public Map<String, IFiledConfigModel> getTypeConfigMap() {
        return new HashMap<>();
    }
}