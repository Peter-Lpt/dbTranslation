package com.qs.dbTranslation.controller;

import com.qs.dbTranslation.db.model.base.DataResponse;
import com.qs.dbTranslation.db.model.base.SuccessResponse;
import com.qs.dbTranslation.service.DbGenService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;

@Controller
@ResponseBody
public class DbGenController {

    @Resource
    private DbGenService dbGenService;

    @GetMapping("/dbGen/generateCode")
    public DataResponse generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames) throws Exception {
        dbGenService.generateCode(dbName, tableNames, templateKey, removeSuffix, filterFileNames);
        return new SuccessResponse();
    }
}
