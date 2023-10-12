package com.qs.dbTranslation.controller;

import java.sql.SQLException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.alibaba.fastjson.JSONArray;
import com.qs.dbTranslation.util.DbTrUtil;

/**
 * DB转换控制类
 *
 * @author qs
 */
@Controller
public class DbTrController {

	@GetMapping("/test")
	public String test() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
		JSONArray tableInfo = DbTrUtil.getTableInfo(url, "root", "test", "DB");
		return tableInfo.toJSONString();
	}

	@GetMapping("/test2")
	public String test2() throws SQLException {
		JSONArray tableInfo = DbTrUtil.getTableInfo2("test");
		return tableInfo.toJSONString();
	}

}
