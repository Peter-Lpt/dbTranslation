package com.qs.db.translation.gen.rule.context.impl;

import com.alibaba.fastjson.JSONObject;
import com.qs.db.translation.gen.model.DbGenConfModel;
import com.qs.db.translation.gen.rule.context.AbstractDbGenRuleImpl;
import org.beetl.core.GroupTemplate;

import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 默认生成规则实现
 */
public class DefaultDbGenRuleImpl extends AbstractDbGenRuleImpl {

    @Override
    public void genCode(GroupTemplate gt, String outputPath, String rootPath, File templateFile, Collection<String> dbTypes, Collection<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo) {
        String fileName = templateFile.getName();
        String path = templateFile.getPath().replace("src/main/resources/", "");
        Boolean tableFlag = tableFlag();
        Boolean typeFlag = dbTypeFlag();
        if (!confModel.getSpecialFileMap().containsKey(fileName) && confModel.getOtherFileDefaultRuleFlag()) {
            tableFlag = true;
        }
        // 移除前置
        List<String> tableRemoveList = tableList.stream().map(item -> item.replace(removeSuffix, "")).collect(Collectors.toList());
        if (typeFlag && tableFlag) {
            for (String dbType : dbTypes) {
                for (String tableName : tableRemoveList) {
                    super.handleGenCode(gt, path, dbType, tableName, fileName, rootPath, templateInfo);
                }
            }
        } else if (typeFlag) {
            for (String dbType : dbTypes) {
                super.handleGenCode(gt, path, dbType, "", fileName, rootPath, templateInfo);
            }
        } else if (tableFlag) {
            for (String tableName : tableRemoveList) {
                tableName = tableName.replace(removeSuffix, "");
                super.handleGenCode(gt, path, "", tableName, fileName, rootPath, templateInfo);
            }
        } else {
            super.handleGenCode(gt, path, "", "", fileName, rootPath, templateInfo);
        }
    }

}
