package com.qs.db.translation.service;

import com.qs.db.translation.gen.model.pojo.DbGenResponse;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;

/**
 * DB 生成code 服务类
 *
 * @author qs
 */
public interface DbGenService {

    /**
     * 生成代码
     */
    void generateCode(DbGenResponse dbGenResponse);

    /**
     * 生成代码 zip 下载
     */
    ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey);
}
