package com.qs.dbTranslation.service.impl;

import com.qs.dbTranslation.common.model.DBCommonModel;
import com.qs.dbTranslation.db.model.DbTableModel;
import com.qs.dbTranslation.mapper.DbCommonMapper;
import com.qs.dbTranslation.mapper.DbTrMapper;
import com.qs.dbTranslation.service.DbCommonService;
import com.qs.dbTranslation.service.DbTrService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * DB 公共服务实现类
 *
 * @author qs
 */
@Service
public class DbCommonServiceImpl implements DbCommonService {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbCommonServiceImpl.class);

    @Resource
    private DbCommonMapper dbCommonMapper;

    @Override
    public List<DBCommonModel> queryDbList() {
        return dbCommonMapper.queryDbList();
    }

    @Override
    public List<DbTableModel> queryTableList(String dbName) {
        return dbCommonMapper.queryTableInfo(dbName, Collections.emptyList());
    }
}
