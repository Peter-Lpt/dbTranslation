package com.qs.db.translation.config;

import org.beetl.core.GroupTemplate;
import org.beetl.core.resource.ClasspathResourceLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

// @Configuration
public class BeetlConf {
    // 模板根目录
    @Value("${beetl.templatesPath}")
    String templatesPath;

    @Bean(name = "beetlConfig")
    public GroupTemplate getBeetlGroupUtilConfiguration() {
        GroupTemplate groupTemplate = new GroupTemplate();
        // 获取Spring Boot 的ClassLoader
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        if (loader == null) {
            loader = BeetlConf.class.getClassLoader();
        }
        ClasspathResourceLoader cploder = new ClasspathResourceLoader(loader, templatesPath);
        groupTemplate.setResourceLoader(cploder);
        groupTemplate.setClassLoader(loader);

        return groupTemplate;
    }
}