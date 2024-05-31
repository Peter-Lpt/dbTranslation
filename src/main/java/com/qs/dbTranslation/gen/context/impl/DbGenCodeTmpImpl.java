package com.qs.dbTranslation.gen.context.impl;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.model.DbGenConfModel;
import com.qs.dbTranslation.gen.model.DbGenFileRuleModel;

public class DbGenCodeTmpImpl implements DbGenCodeApi {
	/**
	 * 默认 路径在 resources
	 */
	@Override
	public String templatePath() {
		return "beetl/template/tmp";
	}

	@Override
	public DbGenConfModel templateFileConfig() {
		Map<String, DbGenFileRuleModel> fileRuleModelMap = new HashMap<>();
		fileRuleModelMap.put("Adapter.java", new DbGenFileRuleModel(true));
		DbGenFileRuleModel defaultFileRuleModel = new DbGenFileRuleModel();
		defaultFileRuleModel.setTableGenFlag(true);
		defaultFileRuleModel.setDbTypeGenFlag(false);

		DbGenConfModel confModel = new DbGenConfModel();
		confModel.setOtherFileDefaultRuleFlag(true);
		confModel.setFileNameGenRuleMap(fileRuleModelMap);
		return confModel;
	}

}
