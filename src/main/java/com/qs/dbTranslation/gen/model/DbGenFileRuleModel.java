package com.qs.dbTranslation.gen.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * db 生成代码 文件生成规则 model
 */
@Data
@NoArgsConstructor
public class DbGenFileRuleModel {

    /**
     * 依据数据库类型来生成
     */
    private Boolean dbTypeGenFlag;

    /**
     * 依据表来生成
     */
    private Boolean tableGenFlag;

    /**
     * 生成规则
     * one 生成一次
     * table 每个表都生成一次
     * db 每个库都生成一次
     */
    private List<String> genRules;

    public DbGenFileRuleModel(Boolean dbTypeGenFlag) {
        this.dbTypeGenFlag = dbTypeGenFlag;
        this.tableGenFlag = true;
    }

    public DbGenFileRuleModel(Boolean dbTypeGenFlag, Boolean tableGenFlag) {
        this.dbTypeGenFlag = dbTypeGenFlag;
        this.tableGenFlag = tableGenFlag;
    }

}
