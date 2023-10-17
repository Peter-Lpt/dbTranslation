package com.qs.dbTranslation.config;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import cn.hutool.extra.spring.SpringUtil;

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
