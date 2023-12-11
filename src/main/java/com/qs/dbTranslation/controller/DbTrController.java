package com.qs.dbTranslation.controller;

import java.sql.SQLException;
import java.util.Map;
import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONArray;
import com.qs.dbTranslation.model.base.DataResponse;
import com.qs.dbTranslation.model.base.SuccessResponse;
import com.qs.dbTranslation.service.DbTrService;
import com.qs.dbTranslation.util.DbTrUtil;

/**
 * DB转换控制类
 *
 * @author qs
 */
@Controller
@ResponseBody
public class DbTrController {

	@Resource
	private DbTrService dbTrService;

	@GetMapping("/test")
	public DataResponse test(String dbName, String userName, String password, String tableName) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/" + dbName + "?useSSL=false&serverTimezone=UTC";
		JSONArray tableInfo = DbTrUtil.getTableInfo(url, userName, password, dbName, tableName);
		return new SuccessResponse(tableInfo);
	}

	/**
	 * 生成sql
	 */
	@GetMapping("/bdTr/getCreateSql")
	public DataResponse getCreateSql(String dbName, String tableName, String dbType) throws SQLException {
		String generateSql = dbTrService.getCreateSql(dbName, tableName, dbType);
		return new SuccessResponse(generateSql);
	}

	/**
	 * 生成sql 全部
	 */
	@GetMapping("/bdTr/getAllCreateSql")
	public DataResponse getAllCreateSql(String dbName, String tableName) throws SQLException {
		Map<String, String> generateSql = dbTrService.getAllCreateSql(dbName, tableName);
		return new SuccessResponse(generateSql);
	}

}
