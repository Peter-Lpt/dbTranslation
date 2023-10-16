package com.qs.dbTranslation.controller;

import java.sql.SQLException;

import com.qs.dbTranslation.model.base.DataResponse;
import com.qs.dbTranslation.model.base.SuccessResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.alibaba.fastjson.JSONArray;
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

    @GetMapping("/test")
    public String test() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
        JSONArray tableInfo = DbTrUtil.getTableInfo(url, "root", "test", "DB");
        return tableInfo.toJSONString();
    }

    @GetMapping("/test2")
    public DataResponse test2() throws SQLException {
        JSONArray tableInfo = DbTrUtil.getTableInfo2("db_tr_user");
        return new SuccessResponse(tableInfo);
    }

}
