package com.qs.db.translation.gen.rule.context;

import com.alibaba.fastjson.JSONObject;
import com.qs.db.translation.gen.model.DbGenConfModel;
import org.beetl.core.GroupTemplate;

import java.io.File;
import java.util.Collection;

/**
 * DB生成规则API
 */
public interface DbGenRuleApi {

    /**
     * 获取文件名称
     */
    String getFileName(String dbType, String tableName, String fileName);

    /**
     * 生成代码
     */
    void genCode(GroupTemplate gt, String outputPath, String rootPath, File templateFile, Collection<String> dbTypes, Collection<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo);

    /**
     * dbType 循环生成文件
     */
    Boolean dbTypeFlag();

    /**
     * tableName 循环生成文件
     */
    Boolean tableFlag();
}
