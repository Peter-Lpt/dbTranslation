package com.qs.db.translation.gen.model;

import com.qs.db.translation.gen.rule.context.DbGenRuleApi;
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
     * 其他文件默认规则配置 默认规则：循环表，不做不同数据库类型的处理
     */
    private Boolean otherFileDefaultRuleFlag;

    /**
     * 特殊路径 文件名与
     */
    private Map<String, DbGenRuleApi> specialFileMap;

}
