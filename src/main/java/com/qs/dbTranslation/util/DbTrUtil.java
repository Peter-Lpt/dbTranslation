package com.qs.dbTranslation.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.qs.dbTranslation.constant.DbTrIsEnum;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.service.DbTrService;

import cn.hutool.extra.spring.SpringUtil;

/**
 * 处理工具类
 *
 * @author lipt
 */
public class DbTrUtil {

	/**
	 * 连接数据库并获取表信息
	 *
	 * @param url       数据库连接地址
	 * @param username  数据库用户名
	 * @param password  数据库密码
	 * @param tableName 表名
	 * @return 表信息
	 * @throws SQLException 数据库操作异常
	 */
	public static List<DbColumnInfoModel> getTableInfoModels(String url, String username, String password, String tableName) throws SQLException {
		// 加载 MySQL 驱动程序
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		// 建立数据库连接
		Connection conn = DriverManager.getConnection(url, username, password);

		// 创建 Statement 对象
		Statement stmt = conn.createStatement();

		// 表信息获取
		String sql = "SELECT COLUMN_NAME, IS_NULLABLE, DATA_TYPE, CHARACTER_MAXIMUM_LENGTH, COLUMN_COMMENT, ORDINAL_POSITION  FROM information_schema.columns WHERE TABLE_NAME='" + tableName + "' " + "ORDER BY ORDINAL_POSITION ";

		// 执行查询语句
		ResultSet rs = stmt.executeQuery(sql);

		// 处理查询结果
		List<DbColumnInfoModel> list = new ArrayList<>();
		// 处理结果集
		while (rs.next()) {
			DbColumnInfoModel dbColumnInfoModel = new DbColumnInfoModel();
			String columnName = rs.getString("COLUMN_NAME");
			String isNullable = rs.getString("IS_NULLABLE");
			String dataType = rs.getString("DATA_TYPE");
			int dataLength = rs.getInt("CHARACTER_MAXIMUM_LENGTH");
			String columnComment = rs.getString("COLUMN_COMMENT");
			int ordinalPosition = rs.getInt("ORDINAL_POSITION");
			dbColumnInfoModel.setColumnComment(columnComment);
			dbColumnInfoModel.setColumnName(columnName);
			dbColumnInfoModel.setDataType(dataType);
			dbColumnInfoModel.setDataLength(dataLength);
			dbColumnInfoModel.setIsNullable(DbTrIsEnum.trFlag(isNullable));
			dbColumnInfoModel.setOrdinalPosition(ordinalPosition);
			list.add(dbColumnInfoModel);
		}

		// 关闭资源
		rs.close();
		stmt.close();
		conn.close();
		return list;
	}

	/**
	 * 连接数据库并获取表信息
	 *
	 * @param url       数据库连接地址
	 * @param username  数据库用户名
	 * @param password  数据库密码
	 * @param tableName 表名
	 * @return 表信息
	 * @throws SQLException 数据库操作异常
	 */
	public static JSONArray getTableInfo(String url, String username, String password, String tableName) throws SQLException {
		List<DbColumnInfoModel> list = getTableInfoModels(url, username, password, tableName);
		return JSONArray.parseArray(JSON.toJSONString(list));
	}

	/**
	 * 连接数据库并获取表信息
	 *
	 * @param tableName 表名
	 * @return 表信息
	 * @throws SQLException 数据库操作异常
	 */
	public static JSONArray getTableInfo2(String tableName) throws SQLException {
		DbTrService dbTrService = SpringUtil.getBean(DbTrService.class);
		List<DbColumnInfoModel> columnInfo = dbTrService.getColumnInfo(tableName);
		return JSONArray.parseArray(JSON.toJSONString(columnInfo));
	}
}
