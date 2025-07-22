package com.qs.db.translation.gen.context;

import com.qs.db.translation.gen.context.impl.DbGenCodeTmpImpl;

import java.util.HashMap;
import java.util.Map;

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
