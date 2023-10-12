package com.qs.dbTranslation.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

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
}
