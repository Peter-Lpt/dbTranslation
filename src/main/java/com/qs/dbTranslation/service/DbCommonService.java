package com.qs.dbTranslation.service;

import com.qs.dbTranslation.common.model.DBCommonModel;
import com.qs.dbTranslation.db.model.DbTableModel;

import java.util.List;

/**
 * DB 公共服务类
 *
 * @author qs
 */
public interface DbCommonService {

    List<DBCommonModel> queryDbList();

    List<DbTableModel> queryTableList(String dbName);
}
