package com.qs.dbTranslation.context.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;

import com.qs.dbTranslation.constant.DbTrConstant;
import com.qs.dbTranslation.constant.DbTrIsEnum;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.exception.DtException;
import com.qs.dbTranslation.model.DbColumnInfoModel;
import com.qs.dbTranslation.model.DbIndexModel;
import com.qs.dbTranslation.model.DbTableInfo;
import com.qs.dbTranslation.model.config.DbConfigModel;

/**
 * 转换默认实现
 *
 * @author qs
 */
public abstract class TrDefaultImpl implements DbTrStrategyApi {

	/**
	 * 映射map
	 */
	private Map<String, String> map = new HashMap<>();

	@PostConstruct
	private void setMap() throws DtException {
		map = initGetMap();
		if (map.isEmpty()) {
			throw new DtException("需要配置映射关系");
		}
	}

	@Override
	public void export(String path) {

	}

	@Override
	public String getCreateSql(String tableName, DbTableInfo dbTableInfo) {
		StringBuffer sql = new StringBuffer();
		sql.append("CREATE TABLE ").append(tableName).append("(");

		DbConfigModel dbConfigModel = dbConfig();
		boolean primaryIndexFront = dbConfigModel.isPrimaryIndexFront();
		// 组装公共的sql数据
		String columnSql = wrapperColumnSql(tableName, dbTableInfo, primaryIndexFront);
		sql.append(columnSql);

		sql.append(")");
		return sql.toString();
	}

	private String wrapperColumnSql(String tableName, DbTableInfo dbTableInfo, boolean primaryIndexFront) {
		// sql
		StringBuilder columnSql = new StringBuilder();

		// 获取信息
		List<DbColumnInfoModel> columnInfo = dbTableInfo.getColumnInfo();
		List<DbIndexModel> indexModels = dbTableInfo.getIndexModels();
		// 过滤获取主键信息
		DbIndexModel primIndexModel = indexModels.stream().filter(item -> DbTrConstant.PRIMARY.equals(item.getIndexName())).findFirst().orElse(null);
		if (primIndexModel == null) {
			throw new DtException("获取主键[失败]");
		}
		String primColumnName = primIndexModel.getColumnName();
		String tableNamePk = tableName + "_PK";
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
			columnSql.append(columnName).append(" ").append(dataType);
			if (dataLength != null && dataLength != 0) {
				columnSql.append("(").append(dataLength).append(")");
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
	 * 设置map
	 *
	 * @return 配置map
	 */
	public abstract Map<String, String> initGetMap();

	/**
	 * 配置对应数据库的映射的配置。
	 *
	 * @return 对应数据库配置model
	 */
	public abstract DbConfigModel dbConfig();

}