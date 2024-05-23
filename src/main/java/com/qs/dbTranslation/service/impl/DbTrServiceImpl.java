package com.qs.dbTranslation.service.impl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.qs.dbTranslation.context.db.DbTrContext;
import com.qs.dbTranslation.context.db.DbTrStrategyApi;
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

	@Resource private DbTrMapper dbTrMapper;

	@Override
	public String getCreateSql(String dbName, String tableName, String dbType) {
		// 获取db表信息
		DbTableInfo dbTableInfo = getDbTableInfo(dbName, tableName);

		// 获取对应实现类
		DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

		return dbTrStrategyApi.getCreateSql(tableName, dbTableInfo);
	}

	@Override
	public Map<String, String> getAllCreateSql(String dbName, String tableNames) {
		List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
		tableList.removeIf(String::isEmpty);

		// 获取db表信息
		Map<String, DbTableInfo> infoMap = wrapperDbTableInfo(dbName, tableList);

		Map<String, String> result = new LinkedHashMap<>();
		// 获取全部的实现映射
		Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
		for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
			DbTrStrategyApi value = entry.getValue();
			StringBuilder createSql = new StringBuilder();
			for (String table : tableList) {
				createSql.append(value.getCreateSql(table, infoMap.get(table))).append(";\n");
			}
			createSql.delete(createSql.length() - 1, createSql.length());
			result.put(entry.getKey(), createSql.toString());
			LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", entry.getKey());
		}
		return result;
	}

	@Override
	public void generateWriteDirSql(String dbName, String tableNames, String dirPath, Boolean isCover) {
		List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
		tableList.removeIf(String::isEmpty);
		// 获取db表信息
		Map<String, DbTableInfo> infoMap = wrapperDbTableInfo(dbName, tableList);

		Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
		for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
			String key = entry.getKey();
			DbTrStrategyApi value = entry.getValue();
			StringBuilder content = new StringBuilder();
			for (String table : tableList) {
				content.append(value.getCreateSql(table, infoMap.get(table))).append(";\n");
			}
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(dirPath, key + ".sql")))) {
				writer.write(content.toString());
				writer.newLine(); // 如果需要在内容后面添加换行符
			} catch (IOException e) {
				System.err.println("Error writing to file: " + e.getMessage());
			}
			LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", key);
		}

	}

	/**
	 * 获取表信息
	 */
	@Deprecated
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

	/**
	 * 查询全部数据并组装
	 */
	private Map<String, DbTableInfo> wrapperDbTableInfo(String dbName, List<String> tableList) {
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfoByTableList(dbName, tableList);
		// tableAndModelMap
		List<DbIndexModel> indexModels = dbTrMapper.getIndexInfoByTableList(dbName, tableList);
		Map<String, List<DbColumnInfoModel>> tableAndColumnModelMap = columnInfo.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
		Map<String, List<DbIndexModel>> tableAndIndexModelMap = indexModels.stream().collect(Collectors.groupingBy(item -> item.getTableName().toUpperCase()));
		Map<String, DbTableInfo> map = new HashMap<>(tableList.size());
		for (String tableName : tableList) {
			map.put(tableName, new DbTableInfo(tableAndColumnModelMap.get(tableName.toUpperCase()), tableAndIndexModelMap.get(tableName.toUpperCase())));
		}
		return map;
	}

}
