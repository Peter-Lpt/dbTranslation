package com.qs.dbTranslation.gen.context;

import java.util.HashMap;
import java.util.Map;

import com.qs.dbTranslation.gen.context.impl.DbGenCodeTmpImpl;

public class DbGenCodeManager {

	private static final Map<String, DbGenCodeApi> MAP = new HashMap<>();

	static {
		DbGenCodeManager.register("tmp", new DbGenCodeTmpImpl());
	}

	public static DbGenCodeApi getInstance(String templateKey) {
		return MAP.get(templateKey);
	}

	public static void register(String key, DbGenCodeApi genCodeApi) {
		MAP.put(key, genCodeApi);
	}


}
