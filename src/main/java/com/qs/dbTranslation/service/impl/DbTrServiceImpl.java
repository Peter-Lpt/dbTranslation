package com.qs.dbTranslation.service.impl;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.qs.dbTranslation.extend.db.context.DbTrContext;
import com.qs.dbTranslation.extend.db.context.DbTrStrategyApi;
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

	public static final Logger LOGGER = LoggerFactory.getLogger(DbTrServiceImpl.class);

	@Resource
	private DbTrMapper dbTrMapper;

	@Override
	public String getCreateSql(String dbName, String tableName, String dbType) {
		// 获取db表信息
		DbTableInfo dbTableInfo = getDbTableInfo(dbName, tableName);

		// 获取对应实现类
		DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

		return dbTrStrategyApi.getCreateSql(tableName, dbTableInfo);
	}

	@Override
	public Map<String, String> getAllCreateSql(String dbName, String tableName) {
		List<String> tableNameList = Collections.singletonList(tableName);
		if (tableName != null && tableName.contains(",")) {
			tableNameList = Arrays.asList(tableName.split(","));
		}

		// 获取db表信息
		Map<String, DbTableInfo> infoMap = new HashMap<>(tableNameList.size());
		for (String table : tableNameList) {
			// 获取db表信息
			DbTableInfo dbTableInfo = getDbTableInfo(dbName, table);
			infoMap.put(table, dbTableInfo);
		}

		Map<String, String> result = new HashMap<>();
		// 获取全部的实现映射
		Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
		for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
			DbTrStrategyApi value = entry.getValue();
			StringBuilder createSql = new StringBuilder();
			for (String table : tableNameList) {
				createSql.append(value.getCreateSql(table, infoMap.get(table))).append(";\n");
			}
			createSql.delete(createSql.length()-1, createSql.length());
			result.put(entry.getKey(), createSql.toString());
			LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", entry.getKey());
		}
		return result;
	}

	/**
	 * 获取表信息
	 */
	private DbTableInfo getDbTableInfo(String dbName, String tableName) {
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfo(dbName, tableName);
		// 获取表索引
		List<DbIndexModel> indexModels = dbTrMapper.getIndexInfo(dbName, tableName);
		// [暂时不做外键的处理]
		DbTableInfo dbTableInfo = new DbTableInfo();
		dbTableInfo.setColumnInfo(columnInfo);
		dbTableInfo.setIndexModels(indexModels);
		return dbTableInfo;
	}

}
