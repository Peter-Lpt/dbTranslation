package com.qs.dbTranslation.context.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;

import com.qs.dbTranslation.constant.DbTrIsEnum;
import com.qs.dbTranslation.context.DbTrStrategyApi;
import com.qs.dbTranslation.exception.DtException;
import com.qs.dbTranslation.model.DbColumnInfoModel;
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

		String columnSql = wrapperColumnSql(dbTableInfo.getColumnInfo());
		sql.append(columnSql);

		DbConfigModel dbConfigModel = dbConfig();
		boolean primaryIndexFront = dbConfigModel.isPrimaryIndexFront();

		sql.append(")");
		return sql.toString();
	}

	private String wrapperColumnSql(List<DbColumnInfoModel> columnInfo) {
		DbConfigModel dbConfigModel = dbConfig();
		boolean showNull = dbConfigModel.isShowNull();
		StringBuilder columnSql = new StringBuilder();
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
			if (!DbTrIsEnum.trFlag(isNullable)) {
				columnSql.append(" NOT NULL");
			} else if (showNull) {
				columnSql.append(" NULL");
			}
			if (defaultValue != null) {
				columnSql.append(" DEFAULT \"").append(defaultValue).append("\"");
			}
			columnSql.append(",");
		}
		columnSql.delete(columnSql.length() - 1, columnSql.length());
		return columnSql.toString();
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