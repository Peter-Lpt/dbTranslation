package com.qs.db.translation.db.context.impl.empty;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NOTHING;
import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * 空实现 用于测试
 *
 * @author qs
 */
public class TrEmptyImpl extends TrAbstractApi {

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
        IFiledConfigModel empty = new IFiledConfigModel("", COLUMN_VAL_NO_HAVE);
        IFiledConfigModel empty2 = new IFiledConfigModel("", COLUMN_VAL_NOTHING);
        map.put("int", null);
        map.put("tinyint", null);
        map.put("smallint", null);
        map.put("mediumint", null);
        map.put("bigint", null);
        map.put("float", null);
        map.put("double", null);
        map.put("decimal", null);
        map.put("char", null);
        map.put("varchar", null);
        map.put("text", null);
        map.put("mediumtext", null);
        map.put("longtext", null);
        map.put("date", null);
        map.put("time", null);
        map.put("datetime", null);
        map.put("timestamp", null);
        map.put("boolean", null);
        map.put("blob", null);
        map.put("tinyblob", null);
        map.put("mediumblob", null);
        map.put("longblob", null);
        return map;
    }
}
