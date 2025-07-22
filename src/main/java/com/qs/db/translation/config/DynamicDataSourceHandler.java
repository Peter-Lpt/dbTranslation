package com.qs.db.translation.config;

import cn.hutool.extra.spring.SpringUtil;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import javax.sql.DataSource;

/**
 * 继承数据源扩展类
 *
 * @author Administrator
 */
public class DynamicDataSourceHandler extends AbstractRoutingDataSource {
    /**
     * 初始化主数据源到ThreadLocal中
     */
    private static final ThreadLocal<DataSource> DATASOURCE = ThreadLocal.withInitial(() -> SpringUtil.getBean("defaultDataSource"));

    @Override
    protected Object determineCurrentLookupKey() {
        return null;
    }

    @Override
    protected DataSource determineTargetDataSource() {
        return getDataSource();
    }

    public static DataSource getDataSource() {
        return DynamicDataSourceHandler.DATASOURCE.get();
    }

    public static void setDataSource(DataSource dataSource) {
        DynamicDataSourceHandler.DATASOURCE.set(dataSource);
    }

    public static void clear() {
        DynamicDataSourceHandler.DATASOURCE.remove();
    }
}
