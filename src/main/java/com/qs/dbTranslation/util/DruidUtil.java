package com.qs.dbTranslation.util;

import org.springframework.stereotype.Component;

import com.alibaba.druid.pool.DruidDataSource;
import com.qs.dbTranslation.config.DynamicDataSourceHandler;
import com.qs.dbTranslation.model.DataSourceModel;

@Component
public class DruidUtil {

    public void switchDB(String dataSourceId){
    	//该Model的数据实际中应该是传参过来或去数据库查表
        DataSourceModel dataSourceModel=new DataSourceModel("root","root","jdbc:mysql://localhost:3306/qb_qbbs?characterEncoding=utf8&serverTimezone=GMT%2B8","com.mysql.cj.jdbc.Driver");
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setDriverClassName(dataSourceModel.getDriverClassName());
        dataSource.setUrl(dataSourceModel.getUrl());
        dataSource.setUsername(dataSourceModel.getUsername());
        dataSource.setPassword(dataSourceModel.getPassword());
        DynamicDataSourceHandler.setDataSource(dataSource);
    }
}