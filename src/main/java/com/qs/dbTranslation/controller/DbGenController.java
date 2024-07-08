package com.qs.dbTranslation.controller;

import com.qs.dbTranslation.db.model.base.DataResponse;
import com.qs.dbTranslation.db.model.base.SuccessResponse;
import com.qs.dbTranslation.service.DbGenService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.io.IOException;

/**
 * DB 生成 控制类
 *
 * @author qs
 */
@Controller
@ResponseBody
public class DbGenController {

    @Resource
    private DbGenService dbGenService;

    @PostMapping("/dbGen/generateCode")
    public DataResponse generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames, String packagePath, String paramsInfo) throws Exception {
        dbGenService.generateCode(dbName, tableNames, templateKey, removeSuffix, filterFileNames, packagePath, paramsInfo);
        return new SuccessResponse();
    }

    @GetMapping("dbGen/downloadZip")
    public ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey) throws IOException {
        return dbGenService.downloadGenZipFile(templateKey);
    }
}
