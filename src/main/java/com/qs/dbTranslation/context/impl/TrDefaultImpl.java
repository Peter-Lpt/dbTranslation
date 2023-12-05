package com.qs.dbTranslation.context.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.qs.dbTranslation.constant.DbTrConstant;
import com.qs.dbTranslation.constant.DbTrIsEnum;
import com.qs.dbTranslation.constant.DbTrTypeConstant;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.exception.DtException;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.model.DbIndexModel;
import com.qs.dbTranslation.model.DbTableInfo;
import com.qs.dbTranslation.model.IFiledConfigModel;
import com.qs.dbTranslation.model.config.DbConfigModel;

/**
 * 转换默认实现
 *
 * @author qs
 */
public abstract class TrDefaultImpl implements DbTrStrategyApi {

	/**
	 * 获取类型映射map
	 */
	private final Map<String, String> typeMap = new HashMap<>();

	/**
	 * 获取类型值映射map
	 */
	private final Map<String, Integer> typeValMap = new HashMap<>();

	/**
	 * 类型配置映射map
	 */
	private final Map<String, IFiledConfigModel> typeConfigMap = new HashMap<>();

	public void setTypeMap(Map<String, String> typeMap) {
		for (Map.Entry<String, String> entry : typeMap.entrySet()) {
			this.typeMap.put(entry.getKey().toUpperCase(), entry.getValue().toUpperCase());
		}
	}

	public void setTypeValMap(Map<String, Integer> typeValMap) {
		for (Map.Entry<String, Integer> entry : typeValMap.entrySet()) {
			this.typeValMap.put(entry.getKey().toUpperCase(), entry.getValue());
		}
	}

	public void setTypeConfigMap(Map<String, IFiledConfigModel> typeConfigMap) {
		for (Map.Entry<String, IFiledConfigModel> entry : typeConfigMap.entrySet()) {
			this.typeConfigMap.put(entry.getKey().toUpperCase(), entry.getValue());
		}
	}

	@Override
	public void export(String path) {

	}

	@Override
	public String getCreateSql(String tableName, DbTableInfo dbTableInfo) {
		StringBuilder sql = new StringBuilder();
		sql.append("CREATE TABLE ").append(tableName).append("(");

		DbConfigModel dbConfigModel = dbConfig();
		boolean primaryIndexFront = dbConfigModel.isPrimaryIndexFront();
		// 组装公共的sql数据
		String columnSql = wrapperColumnSql(tableName, dbTableInfo, primaryIndexFront);
		sql.append(columnSql);

		sql.append(")");
		return sql.toString();
	}

	/**
	 * 组装字段sql
	 */
	private String wrapperColumnSql(String tableName, DbTableInfo dbTableInfo, boolean primaryIndexFront) {
		// map 赋值
		setTypeConfigMap(getTypeConfigMap());
		// sql
		StringBuilder columnSql = new StringBuilder();

		// 获取信息
		List<DbColumnInfoModel> columnInfo = dbTableInfo.getColumnInfo();
		List<DbIndexModel> indexModels = dbTableInfo.getIndexModels();
		// 获取主键信息
		DbIndexModel primIndexModel = indexModels.stream().filter(item -> DbTrConstant.PRIMARY.equals(item.getIndexName())).findFirst().orElse(null);
		if (primIndexModel == null) {
			throw new DtException("获取主键[失败]");
		}
		String primColumnName = primIndexModel.getColumnName();
		String tableNamePk = tableName + "_PK";
		// pk索引名称的缩略处理
		tableNamePk = handleTableNamePk(tableNamePk);
		String primColumnSql = ",CONSTRAINT " + tableNamePk + " PRIMARY KEY (" + primColumnName + ")";

		DbConfigModel dbConfigModel = dbConfig();
		boolean showNull = dbConfigModel.isShowNull();
		for (DbColumnInfoModel model : columnInfo) {
			String columnName = model.getColumnName();
			String dataType = model.getDataType();
			Integer dataLength = model.getDataLength();
			Boolean defaultValue = model.getDefaultValue();
			String isNullable = model.getIsNullable();
			String columnType = model.getColumnType();

			// 大写 dataType
			dataType = dataType.toUpperCase();

			// 数据类型处理
			String iDataType = this.handleDataType(dataType);
			// 数据长度映射处理
			String dataLengthStr = this.handleDataLength(dataType, dataLength, columnType);

			// 组装sql
			columnSql.append(columnName).append(" ").append(iDataType);
			if (dataLengthStr != null && !"".equals(dataLengthStr)) {
				columnSql.append("(").append(dataLengthStr).append(")");
			}
			if (columnName.equals(primColumnName)) {
				columnSql.append(" NOT NULL");
				if (primaryIndexFront) {
					primColumnSql = " PRIMARY KEY CONSTRAINT " + tableNamePk;
					columnSql.append(primColumnSql);
				}
			} else {
				if (DbTrIsEnum.trFlag(isNullable)) {
					columnSql.append(" NOT NULL");
				} else if (showNull) {
					columnSql.append(" NULL");
				}
				if (defaultValue != null) {
					columnSql.append(" DEFAULT \"").append(defaultValue).append("\"");
				}
			}
			columnSql.append(",");
		}
		columnSql.delete(columnSql.length() - 1, columnSql.length());
		if (!primaryIndexFront) {
			columnSql.append(primColumnSql);
		}
		return columnSql.toString();
	}

	/**
	 * 处理字段长度数据
	 */
	private String handleDataLength(String dataType, Integer dataLength, String columnType) {
		String upperCaseColumnType = columnType.toUpperCase();
		if (typeConfigMap.containsKey(dataType)) {
			IFiledConfigModel configModel = typeConfigMap.get(dataType);
			if (configModel.getTypeVal() != null) {
				if (configModel.getTypeVal().equals(DbTrTypeConstant.COLUMN_VAL_NO_HAVE)) {
					return null;
				}
				return null;
			}
		}
		if (dataLength == null) {
			// 获取columnType括号中的数据。
			String regex = "\\((.*?)\\)";
			// 编译正则表达式
			Pattern pattern = Pattern.compile(regex);
			// 创建匹配器
			Matcher matcher = pattern.matcher(upperCaseColumnType);
			// 使用非贪婪匹配
			if (matcher.find()) {
				String val = matcher.group(1);
				if (val.contains(",")) {
					val = val.split(",")[0];
				}
				return val;
			}
		}
		// 需要处理
		return dataLength + "";
	}

	/**
	 * 处理数据类型
	 */
	private String handleDataType(String dataType) {
		if (typeConfigMap.containsKey(dataType)) {
			IFiledConfigModel configModel = typeConfigMap.get(dataType);
			String type = configModel.getType();
			if (type == null || "".equals(type)) {
				return dataType;
			}
			return type.toUpperCase();
		}
		return dataType;
	}

	/**
	 * 处理字段pk索引名称 限制PK长度处理
	 */
	private String handleTableNamePk(String tableNamePk) {
		if (tableNamePk == null) {
			return null;
		}
		if (tableNamePk.length() <= DbTrConstant.LIMIT_PK) {
			return tableNamePk;
		} else {
			int length = tableNamePk.length();
			String[] split = tableNamePk.split("_");
			List<String> resultList = new ArrayList<>(split.length - 1);
			for (int i = split.length - 1; i > 0; i--) {
				String str = split[i];
				if (!"PK".equalsIgnoreCase(str) && length > DbTrConstant.LIMIT_PK) {
					int strLen = str.length();
					int sLen = Math.min(strLen, 3);
					str = str.substring(0, sLen);
					int cLen = strLen - str.length();
					length -= cLen;
				}
				resultList.add(0, str);
			}
			return String.join("_", resultList);
		}
	}

	/**
	 * 获取类型映射map
	 *
	 * @return 类型映射map
	 */
	public abstract Map<String, IFiledConfigModel> getTypeConfigMap();

	/**
	 * 配置对应数据库的映射的配置。
	 *
	 * @return 对应数据库配置model
	 */
	public abstract DbConfigModel dbConfig();

}