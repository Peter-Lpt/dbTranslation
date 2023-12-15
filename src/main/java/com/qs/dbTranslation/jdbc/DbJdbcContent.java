package com.qs.dbTranslation.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.model.DbIndexModel;

/**
 * DB jdbc 调用类
 *
 * @author qs
 */
@Service
public class DbJdbcContent {

	/**
	 * 数据库连接地址
	 */
	@Value("${spring.datasource.url}")
	private String url;

	/**
	 * 数据库用户名
	 */
	@Value("${spring.datasource.username}")
	private String username;

	/**
	 * 数据库密码
	 */
	@Value("${spring.datasource.password}")
	private String password;

	public DbJdbcContent(String url, String username, String password) {
		this.url = url;
		this.username = username;
		this.password = password;
	}

	public DbJdbcContent() {
	}

	/**
	 * 连接数据库并获取表信息
	 *
	 * @param dbName 数据库名
	 * @param tableName 表名
	 * @return 表信息
	 */
	public List<DbColumnInfoModel> getColumnInfo(String dbName, String tableName) {
		// 加载 MySQL 驱动程序
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		try {
			// 建立数据库连接
			Connection conn = DriverManager.getConnection(url, username, password);

			// 创建 Statement 对象
			Statement stmt = conn.createStatement();

			// 表信息获取
			String sql = "SELECT COLUMN_NAME, IS_NULLABLE, DATA_TYPE, CHARACTER_MAXIMUM_LENGTH as dataLength, COLUMN_COMMENT, ORDINAL_POSITION, COLUMN_TYPE  FROM information_schema.columns WHERE TABLE_SCHEMA ='" + dbName + "' AND TABLE_NAME='" + tableName + "' " + "ORDER BY ORDINAL_POSITION ";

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
				int dataLength = rs.getInt("dataLength");
				String columnComment = rs.getString("COLUMN_COMMENT");
				int ordinalPosition = rs.getInt("ORDINAL_POSITION");
				String columnType = rs.getString("COLUMN_TYPE");
				dbColumnInfoModel.setColumnComment(columnComment);
				dbColumnInfoModel.setColumnName(columnName);
				dbColumnInfoModel.setDataType(dataType);
				dbColumnInfoModel.setDataLength(dataLength);
				dbColumnInfoModel.setIsNullable(isNullable);
				dbColumnInfoModel.setOrdinalPosition(ordinalPosition);
				dbColumnInfoModel.setColumnType(columnType);
				list.add(dbColumnInfoModel);
			}

			// 关闭资源
			rs.close();
			stmt.close();
			conn.close();
			return list;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * 获取索引
	 *
	 * @param dbName 数据库名
	 * @param tableName 表名
	 */
	public List<DbIndexModel> getIndexInfo(String dbName, String tableName) {
		// 加载 MySQL 驱动程序
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		try {
			// 建立数据库连接
			Connection conn = DriverManager.getConnection(url, username, password);

			// 创建 Statement 对象
			Statement stmt = conn.createStatement();

			// 表信息获取
			String sql = "SELECT TABLE_NAME,INDEX_SCHEMA,INDEX_NAME,NON_UNIQUE,COLUMN_NAME,SEQ_IN_INDEX,NULLABLE FROM information_schema.statistics WHERE TABLE_SCHEMA ='" + dbName +"' AND TABLE_NAME='" + tableName + "' ";

			// 执行查询语句
			ResultSet rs = stmt.executeQuery(sql);

			// 处理查询结果
			List<DbIndexModel> list = new ArrayList<>();
			// 处理结果集
			while (rs.next()) {
				DbIndexModel dbIndexModel = new DbIndexModel();
				String indexSchema = rs.getString("INDEX_SCHEMA");
				String indexName = rs.getString("INDEX_NAME");
				int nonUnique = rs.getInt("NON_UNIQUE");
				String columnName = rs.getString("COLUMN_NAME");
				int seqInIndex = rs.getInt("SEQ_IN_INDEX");
				String nullable = rs.getString("NULLABLE");
				dbIndexModel.setTableName(tableName);
				dbIndexModel.setIndexName(indexSchema);
				dbIndexModel.setIndexName(indexName);
				dbIndexModel.setNonUnique(nonUnique);
				dbIndexModel.setColumnName(columnName);
				dbIndexModel.setSeqInIndex(seqInIndex);
				dbIndexModel.setNullable(nullable);
				list.add(dbIndexModel);
			}
			// 关闭资源
			rs.close();
			stmt.close();
			conn.close();
			return list;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}
