package com.qs.dbTranslation.config;

import java.sql.SQLException;

import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DruidConfig {

    @Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Bean(name = "dataSource")
    public DataSource druidDataSource() throws SQLException {
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setUrl(dbUrl);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        dataSource.setDriverClassName(driverClassName);

        // 调整以适应服务器规格和数据库负载的初始大小和最小空闲连接数
        dataSource.setInitialSize(10);
        dataSource.setMinIdle(5);

        // 调整最大活跃连接数以适应服务器规格和数据库负载
        dataSource.setMaxActive(50);

        // 调整最长等待时间以符合业务需求
        dataSource.setMaxWait(30000); // 30秒

        // 启用合并SQL和定义慢SQL的标准
        dataSource.setConnectionProperties("druid.stat.mergeSql=true;druid.stat.slowSqlMillis=5000");

        // 如果需要使用特定过滤器，取消以下行的注释
        // dataSource.setFilters("stat,wall,log4j");

        return dataSource;
    }
}