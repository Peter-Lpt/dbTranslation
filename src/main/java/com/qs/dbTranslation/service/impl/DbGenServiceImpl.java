package com.qs.dbTranslation.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.resource.FileResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.qs.dbTranslation.gen.context.DbGenCodeApi;
import com.qs.dbTranslation.gen.context.DbGenCodeManager;
import com.qs.dbTranslation.service.DbGenService;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbGenServiceImpl implements DbGenService {

	public static final Logger LOGGER = LoggerFactory.getLogger(DbGenServiceImpl.class);

	@Override
	public void generateCode(String dbName, String tableNames, String templateKey) {
		DbGenCodeApi genCodeApi = DbGenCodeManager.getInstance(templateKey);
		String templatePath = genCodeApi.templatePath();

		FileResourceLoader resourceLoader = new FileResourceLoader("src/main/resources");
		Configuration cfg = null;
		try {
			cfg = Configuration.defaultConfiguration();
		} catch (IOException e) {
			LOGGER.error("beetl 配置异常", e);
		}
		GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);

		String root = resourceLoader.getRoot();
		File file = new File(root, templatePath);
		if (!file.exists()) {
			return;
		}
		Map<String, Object> map = new HashMap<>();
	}
}
