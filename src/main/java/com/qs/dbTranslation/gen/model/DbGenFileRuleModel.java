package com.qs.dbTranslation.gen.model;

import lombok.Data;
import lombok.NoArgsConstructor;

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

    public DbGenFileRuleModel(Boolean dbTypeGenFlag) {
        this.dbTypeGenFlag = dbTypeGenFlag;
        this.tableGenFlag = true;
    }

}
