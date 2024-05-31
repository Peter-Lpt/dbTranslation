package com.qs.dbTranslation.service;

import java.util.List;

/**
 * DB 生成code 服务类
 *
 * @author qs
 */
public interface DbGenService {

	void generateCode(String dbName, String tableNames, String templateKey, String removeSuffix, String filterFileNames);
}
