package com.qs.dbTranslation.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.context.DbTrContext;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.mapper.DbTrMapper;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.service.DbTrService;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbTrServiceImpl implements DbTrService {

	@Resource
	private DbTrMapper dbTrMapper;

	@Override
	public List<DbColumnInfoModel> getColumnInfo(String tableName) {
		return dbTrMapper.getColumnInfo(tableName);
	}

	@Override
	public String generateSql(String tableName, String dbType) {
		// 获取列表信息
		List<DbColumnInfoModel> columnInfo = this.getColumnInfo(tableName);
		// 获取表索引
		// dbTrMapper
		// 获取表相关信息
		// 获取对应实现类
		DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

		JSONObject tableInfo = new JSONObject();
		dbTrStrategyApi.exportStr(tableInfo);
		return "";
	}
}
