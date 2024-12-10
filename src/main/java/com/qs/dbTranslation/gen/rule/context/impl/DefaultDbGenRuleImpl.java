package com.qs.dbTranslation.gen.rule.context.impl;

import com.alibaba.fastjson.JSONObject;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.rule.context.AbstractDbGenRuleImpl;
import org.beetl.core.GroupTemplate;

import java.io.File;
import java.util.Collection;
import java.util.Set;

/**
 * 默认生成规则实现
 */
public class DefaultDbGenRuleImpl extends AbstractDbGenRuleImpl {

    @Override
    public void genCode(GroupTemplate gt, String outputPath, String rootPath, File templateFile, Collection<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo) {
        Set<String> dbTypes = DbTrContext.getDbTypes();
        String fileName = templateFile.getName();
        String path = templateFile.getPath().replace("src/main/resources/", "");
        Boolean tableFlag = tableFlag();
        Boolean typeFlag = dbTypeFlag();
        if (!confModel.getSpecialFileMap().containsKey(fileName) && confModel.getOtherFileDefaultRuleFlag()) {
            tableFlag = true;
        }
        if (typeFlag && tableFlag) {
            for (String dbType : dbTypes) {
                for (String tableName : tableList) {
                    tableName = tableName.replace(removeSuffix, "");
                    super.handleGenCode(gt, path, dbType, tableName, fileName, rootPath, templateInfo);
                }
            }
        } else if (typeFlag) {
            for (String dbType : dbTypes) {
                super.handleGenCode(gt, path, dbType, "", fileName, rootPath, templateInfo);
            }
        } else if (tableFlag) {
            for (String tableName : tableList) {
                tableName = tableName.replace(removeSuffix, "");
                super.handleGenCode(gt, path, "", tableName, fileName, rootPath, templateInfo);
            }
        } else {
            super.handleGenCode(gt, path, "", "", fileName, rootPath, templateInfo);
        }
    }

}
