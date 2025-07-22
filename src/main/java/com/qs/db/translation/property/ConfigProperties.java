package com.qs.db.translation.property;

import org.beetl.core.resource.FileResourceLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConfigProperties {

    @Value("${gen.dir.output}")
    private String genOutputDir;

    /**
     * 获取输出路径
     */
    public String outputPath() {
        try (FileResourceLoader fileResourceLoader = new FileResourceLoader(genOutputDir)) {
            // 使用 fileResourceLoader
            return fileResourceLoader.getRoot();
        }
    }

}