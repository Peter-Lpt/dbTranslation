package com.qs.db.translation.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * 配置mapper包扫描
 *
 * @author qs
 */
@Configuration
@MapperScan(basePackages = {"com.qs.**.mapper"})
public class MapperScanConfiguration {

}