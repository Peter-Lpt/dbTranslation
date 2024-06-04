package com.qs.dbTranslation.service;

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
    void generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames, String packagePath, String paramsInfo);

    /**
     * 生成代码 zip 下载
     */
    ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey);
}
