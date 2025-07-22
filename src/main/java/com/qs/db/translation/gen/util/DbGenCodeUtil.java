package com.qs.db.translation.gen.util;

import cn.hutool.core.text.NamingCase;
import com.alibaba.fastjson.JSONObject;
import com.qs.db.translation.gen.model.DbGenConfModel;
import com.qs.db.translation.gen.rule.context.DbGenRuleApi;
import com.qs.db.translation.gen.rule.context.impl.DefaultDbGenRuleImpl;
import org.beetl.core.GroupTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * db 生成代码 工具类
 *
 * @author qs
 */
public class DbGenCodeUtil {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbGenCodeUtil.class);

    /**
     * 将代码生成到 指定文件中
     *
     * @param gt           beetl 生成引擎
     * @param outputPath   输出路径
     * @param parentPath   模板文件父路径
     * @param fileList     文件列表
     * @param dbTypes      数据库类型集合
     * @param tableList    表名集合
     * @param confModel    配置信息
     * @param removeSuffix 表名后缀
     * @param templateInfo 模板数据  [自定义实现]
     */
    public static void genCodeIntoFile(GroupTemplate gt, String outputPath, String parentPath, List<File> fileList, Collection<String> dbTypes, List<String> tableList, DbGenConfModel confModel, String removeSuffix, JSONObject templateInfo) {
        File outputFile = new File(outputPath);
        if (!outputFile.exists()) {
            boolean mkdirs = outputFile.mkdirs();
            if (mkdirs) {
                LOGGER.info("输出文件夹创建成功");
            } else {
                return;
            }
        }
        Map<String, DbGenRuleApi> specialFileMap = confModel.getSpecialFileMap();
        for (File templateFile : fileList) {
            String rootPath = outputFile.getPath() + File.separator + templateFile.getParent().replace(parentPath, "");
            DbGenRuleApi genRuleApi;
            String fileName = templateFile.getName();
            if (specialFileMap.containsKey(fileName)) {
                genRuleApi = specialFileMap.get(fileName);
            } else {
                genRuleApi = new DefaultDbGenRuleImpl();
            }
            genRuleApi.genCode(gt, outputPath, rootPath, templateFile, dbTypes, tableList, confModel, removeSuffix, templateInfo);
        }
    }

    /**
     * 驼峰，首字母大写
     */
    public static String getUpCamelTableName(String tableName) {
        return NamingCase.toPascalCase(tableName);
    }

    /**
     * 驼峰 halfTableNameUnder
     */
    public static String getHalfTableNameUnder(String tableName) {
        return tableName.toUpperCase().substring(tableName.indexOf('_') + 1);
    }

    static Map<String, String> map = new HashMap<>();

    static {
        map.put("int", "Integer");
        map.put("tinyint", "Integer");
        map.put("smallint", "Integer");
        map.put("mediumint", "Integer");
        map.put("bigint", "Long");
        map.put("float", "Long");
        map.put("double", "Long");
        map.put("decimal", "BigDecimal");
        map.put("char", "String");
        map.put("varchar", "String");
        map.put("text", "String");
        map.put("mediumtext", "String");
        map.put("longtext", "String");
        map.put("date", "Timestamp");
        map.put("time", "Timestamp");
        map.put("datetime", "Timestamp");
        map.put("timestamp", "Timestamp");
        map.put("boolean", "Boolean");
        map.put("blob", "String");
        map.put("tinyblob", "String");
        map.put("mediumblob", "String");
        map.put("longblob", "String");
    }

    public static String fieldTypeDb2Java(String dbFieldType) {
        if (dbFieldType.contains("(")) {
            dbFieldType = dbFieldType.substring(0, dbFieldType.lastIndexOf("("));
        }
        return map.getOrDefault(dbFieldType.toLowerCase(), dbFieldType);
    }

}
