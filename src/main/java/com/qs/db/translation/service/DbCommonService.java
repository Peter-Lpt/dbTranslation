package com.qs.db.translation.service;

import com.qs.db.translation.common.model.DBCommonModel;
import com.qs.db.translation.db.model.DbTableModel;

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
