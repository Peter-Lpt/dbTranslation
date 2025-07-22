package com.qs.db.translation.db.model;

import lombok.Data;

@Data
public class DataSourceModel {
    private String username;
    private String password;
    private String url;
    private String driverClassName;

    public DataSourceModel(String username, String password, String url, String driverClassName) {
        this.username = username;
        this.password = password;
        this.url = url;
        this.driverClassName = driverClassName;
    }
}