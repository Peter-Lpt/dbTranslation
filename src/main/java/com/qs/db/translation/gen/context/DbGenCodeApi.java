package com.qs.db.translation.gen.context;

import com.alibaba.fastjson.JSONObject;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.gen.model.DbGenConfModel;

import java.util.Collection;
import java.util.Map;

/**
 * 生成代码 api
 *
 * @author qs
 */
public interface DbGenCodeApi {

    /**
     * 模板路径
     *
     * @return 返回模板路径
     */
    String templatePath();

    /**
     * 模板文件对应生成配置
     */
    DbGenConfModel templateFileConfig();

    /**
     * 获取模板使用的信息数据
     */
    JSONObject getTemplateInfoData(Collection<String> dbTypes, Map<String, DbTableInfo> infoMap, String removeSuffix, String packagePath, JSONObject paramsInfo);
}
