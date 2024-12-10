package com.qs.dbTranslation.gen.rule.context;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Template;

import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 抽象实现
 */
public abstract class AbstractDbGenRuleImpl implements DbGenRuleApi {
    @Override
    public String getFileName(String dbType, String tableName, String fileName) {
        return fileName;
    }

    @Override
    public Boolean dbTypeFlag() {
        return false;
    }

    @Override
    public Boolean tableFlag() {
        return true;
    }

    @Override
    public void genCode(GroupTemplate gt, String outputPath, String rootPath, File templateFile, Collection<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo) {
        Set<String> dbTypes = DbTrContext.getDbTypes();
        String fileName = templateFile.getName();
        String path = templateFile.getPath().replace("src/main/resources/", "");
        Boolean tableFlag = tableFlag();
        Boolean typeFlag = dbTypeFlag();
        // 移除前置
        List<String> tableRemoveList = tableList.stream().map(item -> item.replace(removeSuffix, "")).collect(Collectors.toList());
        if (typeFlag && tableFlag) {
            for (String dbType : dbTypes) {
                for (String tableName : tableRemoveList) {
                    handleGenCode(gt, path, dbType, tableName, fileName, rootPath, templateInfo);
                }
            }
        } else if (typeFlag) {
            for (String dbType : dbTypes) {
                handleGenCode(gt, path, dbType, "", fileName, rootPath, templateInfo);
            }
        } else if (tableFlag) {
            for (String tableName : tableRemoveList) {
                handleGenCode(gt, path, "", tableName, fileName, rootPath, templateInfo);
            }
        } else {
            handleGenCode(gt, path, "", "", fileName, rootPath, templateInfo);
        }
    }

    protected void handleGenCode(GroupTemplate gt, String path, String dbType, String tableName, String fileName, String rootPath, JSONObject templateInfo) {
        // 获取输出的名称
        String outputFileName = getFileName(dbType, tableName, fileName);
        JSONObject genDataInfo = templateInfo.getJSONObject(tableName);
        JSONObject defaultInfo = templateInfo.getJSONObject("default");
        genDataInfo.putAll(defaultInfo);
        String content = genCode(gt, path, genDataInfo);
        FileUtil.writeUtf8String(content, new File(rootPath, outputFileName));
    }

    protected String genCode(GroupTemplate gt, String filePath, Map<String, Object> map) {
        // 获取模板
        Template t = gt.getTemplate(filePath);
        t.binding(map);
        return t.render();
    }
}
