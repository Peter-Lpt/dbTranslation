package com.qs.db.translation.controller;

import com.qs.db.translation.gen.model.pojo.DbGenResponse;
import com.qs.db.translation.model.DataResponse;
import com.qs.db.translation.model.SuccessResponse;
import com.qs.db.translation.service.DbGenService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public DataResponse generateCode(@Validated @RequestBody DbGenResponse dbGenResponse) throws Exception {
        dbGenService.generateCode(dbGenResponse);
        return new SuccessResponse();
    }

    @GetMapping("dbGen/downloadZip")
    public ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey) throws IOException {
        return dbGenService.downloadGenZipFile(templateKey);
    }
}
