package com.qs.db.translation.db.context;

import com.qs.db.translation.db.model.DbTableInfo;

import java.util.List;
import java.util.Map;

/**
 * 数据转换api类
 *
 * @author qs
 */
public interface DbTrStrategyApi {

    /**
     * 生成创建sql
     *
     * @param tableName   表名称
     * @param dbTableInfo 表数据
     * @return 需要输出的字符串
     */
    String getCreateSql(String tableName, DbTableInfo dbTableInfo);

    /**
     * 生成创建sql
     *
     * @param tableName   表名称
     * @param fieldList   字段列表
     * @param dbTableInfo 表数据
     * @param optType     操作类型 add,modify
     * @return 需要输出的字符串
     */
    String getAlterSql(String tableName, List<String> fieldList, DbTableInfo dbTableInfo, String optType);

    /**
     * sql 转换
     *
     * @param sql 需要转换的sql
     * @return 字符串
     */
    String invertSql(String sql);

    /**
     * 字段长度变动
     *
     * @param fieldLength 字段长度
     * @param fieldType   字段类型
     * @return 处理后字段长度 默认不变
     */
    Long getFieldLength(Long fieldLength, String fieldType);

    /**
     * 配置属性
     *
     * @param properties 数据长度
     */
    TrAbstractApi configProperties(Map<String, Object> properties);
}