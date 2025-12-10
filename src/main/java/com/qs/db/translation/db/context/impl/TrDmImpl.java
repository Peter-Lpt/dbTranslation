package com.qs.db.translation.db.context.impl;

import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;

import java.util.HashMap;
import java.util.Map;

import static com.qs.db.translation.db.constant.DbTrTypeConstant.COLUMN_VAL_NO_HAVE;

/**
 * dm 实现
 *
 * @author qs
 */
public class TrDmImpl extends TrAbstractApi {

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
        IFiledConfigModel clob = new IFiledConfigModel("clob", COLUMN_VAL_NO_HAVE);
        map.put("smallint", new IFiledConfigModel("number"));
        map.put("varchar", new IFiledConfigModel("varchar2"));
        map.put("text", clob);
        map.put("mediumtext", clob);
        map.put("longtext", clob);
        map.put("bigint", new IFiledConfigModel("bigint", COLUMN_VAL_NO_HAVE));
        map.put("int", new IFiledConfigModel("int", COLUMN_VAL_NO_HAVE));
        map.put("date", new IFiledConfigModel("date", COLUMN_VAL_NO_HAVE));
        map.put("time", new IFiledConfigModel("time", COLUMN_VAL_NO_HAVE));
        map.put("datetime", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
        map.put("timestamp", new IFiledConfigModel("timestamp", COLUMN_VAL_NO_HAVE));
        return map;
    }

    @Override
    public Long getFieldLength(Long fieldLength, String fieldType) {
        if (fieldLength == null || "char".equals(fieldType)) {
            return null;
        }
        long length = fieldLength * 3;
        if (length > 1024 && length < 2000) {
            return 2000L;
        } else if (length > 2000) {
            return -1L;
        }
        return length;
    }
}