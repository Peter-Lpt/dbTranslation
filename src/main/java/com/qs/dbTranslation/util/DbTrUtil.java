package com.qs.dbTranslation.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.qs.dbTranslation.extend.db.context.DbTrContext;
import com.qs.dbTranslation.extend.db.context.DbTrStrategyApi;
import com.qs.dbTranslation.jdbc.DbJdbcContent;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.model.DbIndexModel;
import com.qs.dbTranslation.model.DbTableInfo;

import cn.hutool.core.util.StrUtil;

/**
 * 处理工具类
 *
 * @author lipt
 */
public class DbTrUtil {

	public static final Logger LOGGER = LoggerFactory.getLogger(DbTrUtil.class);

	/**
	 * 获取全部的sql信息 <br/>
	 * 默认使用 配置文件中的 db配置
	 */
	public static Map<String, String> getAllCreateSql(String dbName, String tableName) {
		return getAllCreateSql(null, null, null, dbName, tableName);
	}

	/**
	 * 获取全部的sql信息
	 */
	public static Map<String, String> getAllCreateSql(String url, String userName, String password, String dbName, String tableName) {
		// 获取表信息
		DbTableInfo tableInfo = getDbTableInfo(url, userName, password, dbName, tableName);
		Map<String, String> result = new HashMap<>();
		// 获取全部的实现映射
		Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
		for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
			DbTrStrategyApi value = entry.getValue();
			result.put(entry.getKey(), value.getCreateSql(tableName, tableInfo));
			LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", entry.getKey());
		}
		return result;
	}

	/**
	 * 获取表信息
	 */
	private static DbTableInfo getDbTableInfo(String url, String username, String password, String dbName, String tableName) {
		DbJdbcContent jdbcContent;
		if (StrUtil.isEmpty(url) || StrUtil.isEmpty(username) || StrUtil.isEmpty(password)) {
			jdbcContent = new DbJdbcContent();
		} else {
			jdbcContent = new DbJdbcContent(url, username, password);
		}
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = jdbcContent.getColumnInfo(dbName, tableName);
		// 获取表索引
		List<DbIndexModel> indexModels = jdbcContent.getIndexInfo(dbName, tableName);
		// [暂时不做外键的处理]
		DbTableInfo dbTableInfo = new DbTableInfo();
		dbTableInfo.setColumnInfo(columnInfo);
		dbTableInfo.setIndexModels(indexModels);
		return dbTableInfo;
	}
}
