package com.qs.dbTranslation.controller;

import java.sql.SQLException;
import java.util.Map;
import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.qs.dbTranslation.model.base.DataResponse;
import com.qs.dbTranslation.model.base.SuccessResponse;
import com.qs.dbTranslation.service.DbTrService;

/**
 * DB转换控制类
 *
 * @author qs
 */
@Controller
@ResponseBody
public class DbTrController {

	@Resource private DbTrService dbTrService;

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
