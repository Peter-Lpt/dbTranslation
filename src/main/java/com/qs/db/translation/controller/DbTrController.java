package com.qs.db.translation.controller;

import com.qs.db.translation.db.model.DbTrSqlResponse;
import com.qs.db.translation.model.DataResponse;
import com.qs.db.translation.model.SuccessResponse;
import com.qs.db.translation.service.DbTrService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;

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

    /**
     * 单个表 生成sql
     */
    @GetMapping("/dbTr/queryCreateSql")
    public DataResponse queryCreateSql(String dbName, String tableName, String dbType) throws Exception {
        String generateSql = dbTrService.queryCreateSql(dbName, tableName, dbType);
        return new SuccessResponse(generateSql);
    }

    /**
     * 单个表 生成alter sql
     */
    @GetMapping("/dbTr/queryAlterSql")
    public DataResponse queryCreateSql(String dbName, String tableName, String fields, String dbType, String optType) throws Exception {
        String generateSql = dbTrService.queryAlterSql(dbName, tableName, fields, dbType, optType);
        return new SuccessResponse(generateSql);
    }

    /**
     * 生成sql 全部
     */
    @GetMapping("/dbTr/queryAllCreateSql")
    public DataResponse queryAllCreateSql(String dbName, String tableNames) throws Exception {
        List<DbTrSqlResponse> generateSql = dbTrService.queryAllCreateSql(dbName, tableNames);
        return new SuccessResponse(generateSql);
    }

    /**
     * 生成sql 并将对应实现写入到指定目录
     */
    @GetMapping("/dbTr/generateWriteDirSql")
    public DataResponse generateWriteDirSql(String dbName, String tableNames, String dirPath, String writeMode, String dbTypes) throws Exception {
        dbTrService.generateWriteDirSql(dbName, tableNames, dirPath, writeMode, dbTypes);
        return new SuccessResponse();
    }

    /**
     * 转化sql 并将对应实现写入到指定目录
     */
    @GetMapping("/dbTr/invertSqlWriteDir")
    public DataResponse invertSqlWriteDir(String sql, String dirPath, String writeMode) throws Exception {
        dbTrService.invertSqlWriteDir(sql, dirPath, writeMode);
        return new SuccessResponse();
    }

}
