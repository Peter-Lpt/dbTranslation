package com.qs.dbTranslation.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.qs.dbTranslation.context.DbTrContext;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.mapper.DbTrMapper;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.model.DbIndexModel;
import com.qs.dbTranslation.model.DbTableInfo;
import com.qs.dbTranslation.service.DbTrService;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbTrServiceImpl implements DbTrService {

	@Resource private DbTrMapper dbTrMapper;

	@Override
	public String getCreateSql(String dbName, String tableName, String dbType) {
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfo(dbName, tableName);
		// 获取表索引
		List<DbIndexModel> indexModels = dbTrMapper.getIndexInfo(dbName, tableName);
		// [暂时不做外键的处理]
		// 获取对应实现类
		DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

		DbTableInfo dbTableInfo = new DbTableInfo();
		dbTableInfo.setColumnInfo(columnInfo);
		dbTableInfo.setIndexModels(indexModels);
		return dbTrStrategyApi.getCreateSql(tableName, dbTableInfo);
	}

	@Override
	public Map<String, String> getAllCreateSql(String dbName, String tableName) {
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfo(dbName, tableName);
		// 获取表索引
		List<DbIndexModel> indexModels = dbTrMapper.getIndexInfo(dbName, tableName);
		DbTableInfo dbTableInfo = new DbTableInfo();
		dbTableInfo.setColumnInfo(columnInfo);
		dbTableInfo.setIndexModels(indexModels);

		Map<String, String> result = new HashMap<>();
		Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
		for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
			DbTrStrategyApi value = entry.getValue();
			result.put(entry.getKey(), value.getCreateSql(tableName, dbTableInfo));
		}
		return result;
	}
}
