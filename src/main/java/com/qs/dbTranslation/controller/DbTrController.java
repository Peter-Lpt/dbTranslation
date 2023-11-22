package com.qs.dbTranslation.controller;

import java.sql.SQLException;

import javax.annotation.Resource;

import com.qs.dbTranslation.model.base.DataResponse;
import com.qs.dbTranslation.model.base.SuccessResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.alibaba.fastjson.JSONArray;
import com.qs.dbTranslation.service.DbTrService;
import com.qs.dbTranslation.util.DbTrUtil;
import org.springframework.web.bind.annotation.ResponseBody;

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
        JSONArray tableInfo = DbTrUtil.getTableInfo(url, userName, password, tableName);
        return new SuccessResponse(tableInfo);
    }

    @GetMapping("/test2")
    public DataResponse test2(String tableName) throws SQLException {
        JSONArray tableInfo = DbTrUtil.getTableInfo2(tableName);
        return new SuccessResponse(tableInfo);
    }

    /**
     * 生成sql
     */
    @GetMapping("/bdTr/generateSql")
    public DataResponse generateSql(String tableName, String dbType) throws SQLException {
        String generateSql = dbTrService.generateSql(tableName, dbType);
        return new SuccessResponse(generateSql);
    }

}
