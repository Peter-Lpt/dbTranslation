package com.qs.db.translation.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson.JSONObject;
import com.qs.db.translation.db.context.DbTrContext;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.exception.DtException;
import com.qs.db.translation.gen.context.DbGenCodeApi;
import com.qs.db.translation.gen.context.DbGenCodeManager;
import com.qs.db.translation.gen.model.DbGenConfModel;
import com.qs.db.translation.gen.model.pojo.DbGenResponse;
import com.qs.db.translation.gen.util.DbGenCodeUtil;
import com.qs.db.translation.mapper.DbCommonMapper;
import com.qs.db.translation.mapper.DbTrMapper;
import com.qs.db.translation.property.ConfigProperties;
import com.qs.db.translation.service.DbGenService;
import com.qs.db.translation.util.DbUtil;
import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.resource.FileResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbGenServiceImpl implements DbGenService {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbGenServiceImpl.class);

    @Resource
    private DbTrMapper dbTrMapper;

    @Resource
    private DbCommonMapper dbCommonMapper;

    @Resource
    private ConfigProperties properties;

    @Override
    public void generateCode(DbGenResponse dbGenResponse) {
        String dbName = dbGenResponse.getDbName();
        String filterFileNames = dbGenResponse.getFilterFileNames();
        JSONObject paramsInfo = dbGenResponse.getParamsInfo();
        Set<String> dbTypes = dbGenResponse.getDbTypes();
        String packagePath = dbGenResponse.getPackagePath();
        String removeSuffix = dbGenResponse.getRemoveSuffix();
        String tableNames = dbGenResponse.getTableNames();
        String templateKey = dbGenResponse.getTemplateKey();
        if (paramsInfo == null) {
            paramsInfo = new JSONObject();
        }
        List<String> tableList = DbUtil.getTableNameList(tableNames);

        removeSuffix = removeSuffix == null ? "" : removeSuffix;

        DbGenCodeApi genCodeApi = DbGenCodeManager.getInstance(templateKey);
        if (genCodeApi == null) {
            throw new DtException("未找到对应实现，key：" + templateKey);
        }
        DbGenConfModel confModel = genCodeApi.templateFileConfig();
        String templatePath = genCodeApi.templatePath();
        FileResourceLoader resourceLoader = new FileResourceLoader("src/main/resources");
        Configuration cfg = null;
        try {
            cfg = Configuration.defaultConfiguration();
        } catch (IOException e) {
            LOGGER.error("beetl 配置异常", e);
        }
        GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);

        String root = resourceLoader.getRoot();
        File file = new File(root, templatePath);
        if (!file.exists()) {
            return;
        }
        // 过滤指定文件
        List<String> filterFileNameList = new ArrayList<>();
        if (filterFileNames != null) {
            filterFileNameList = new ArrayList<>(Arrays.asList(filterFileNames.split(",")));
            filterFileNameList.removeIf(String::isEmpty);
        }
        List<String> finalFilterFileNameList = filterFileNameList;
        List<File> fileList = FileUtil.loopFiles(file, pathname -> !finalFilterFileNameList.contains(pathname.getName()));
        // 获取db表信息
        Map<String, DbTableInfo> infoMap = DbUtil.wrapperDbTableInfo(dbTrMapper, dbCommonMapper, dbName, tableList);

        // 可以转换的数据库类型
        Set<String> enableDbTypes = DbTrContext.getDbTypes();
        if (dbTypes.isEmpty()) {
            dbTypes = enableDbTypes;
        } else {
            dbTypes.removeIf(dbType -> !enableDbTypes.contains(dbType));
        }
        // 删除前缀后的表名
        JSONObject templateInfo = genCodeApi.getTemplateInfoData(dbTypes, infoMap, removeSuffix, packagePath, paramsInfo);
        // 生成代码到文件中
        DbGenCodeUtil.genCodeIntoFile(gt, properties.outputPath(), file.getParent(), fileList, dbTypes, tableList, confModel, removeSuffix, templateInfo);
    }

    @Override
    public ResponseEntity<FileSystemResource> downloadGenZipFile(String templateKey) {
        // 创建临时目录来存储ZIP文件
        File zip = ZipUtil.zip(new File(properties.outputPath(), templateKey));
        String fileName = "genCode.zip";
        // 设置响应头
        FileSystemResource resource = new FileSystemResource(zip);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
                .body(resource);
    }

}
