package com.qs.dbTranslation.gen.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

/**
 * db生成代码 配置 model
 */
@Data
@EqualsAndHashCode
public class DbGenConfModel {

    /**
     * 其他文件默认规则配置 默认规则：循环表，不做不同数据库的处理
     */
    private Boolean otherFileDefaultRuleFlag;

    /**
     * 模板中 文件名 及其 生成规则的映射
     */
    private Map<String, DbGenFileRuleModel> fileNameGenRuleMap;

}
