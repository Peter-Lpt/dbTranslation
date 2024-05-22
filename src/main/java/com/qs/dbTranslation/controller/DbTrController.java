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
	 * 单个表 生成sql
	 */
	@GetMapping("/bdTr/getCreateSql")
	public DataResponse getCreateSql(String dbName, String tableName, String dbType) throws Exception {
		String generateSql = dbTrService.getCreateSql(dbName, tableName, dbType);
		return new SuccessResponse(generateSql);
	}

	/**
	 * 生成sql 全部
	 */
	@GetMapping("/bdTr/getAllCreateSql")
	public DataResponse getAllCreateSql(String dbName, String tableNames) throws Exception {
		Map<String, String> generateSql = dbTrService.getAllCreateSql(dbName, tableNames);
		return new SuccessResponse(generateSql);
	}

	/**
	 * 生成sql 并将对应实现写入到指定目录
	 */
	@GetMapping("/bdTr/generateWriteDirSql")
	public DataResponse generateWriteDirSql(String dbName, String tableNames, String dirPath, Boolean isCover) throws Exception {
		dbTrService.generateWriteDirSql(dbName, tableNames, dirPath, isCover);
		return new SuccessResponse();
	}

}
