package com.qs.db.translation.db.context;

import com.qs.db.translation.db.constant.DbTrConstant;
import com.qs.db.translation.db.constant.DbTrIsEnum;
import com.qs.db.translation.db.constant.DbTrTypeConstant;
import com.qs.db.translation.db.model.DbColumnInfoModel;
import com.qs.db.translation.db.model.DbIndexModel;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.db.model.IFiledConfigModel;
import com.qs.db.translation.db.model.config.DbConfigModel;
import com.qs.db.translation.exception.DtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 转换默认实现
 *
 * @author qs
 */
public abstract class TrAbstractApi implements DbTrStrategyApi {

    public static final Logger LOGGER = LoggerFactory.getLogger(TrAbstractApi.class);

    private static final Pattern COLUMN_TYPE_PATTERN = Pattern.compile("\\((.*?)\\)");

    /**
     * 类型配置映射map
     */
    private final Map<String, IFiledConfigModel> typeConfigMap = new HashMap<>();

    private Map<String, Object> properties = new HashMap<>();

    public void setTypeConfigMap(Map<String, IFiledConfigModel> typeConfigMap) {
        for (Map.Entry<String, IFiledConfigModel> entry : typeConfigMap.entrySet()) {
            if (entry.getValue() != null) {
                this.typeConfigMap.put(entry.getKey().toUpperCase(), entry.getValue());
            }
        }
    }

    public TrAbstractApi() {
        // map 赋值
        setTypeConfigMap(getTypeConfigMap());
    }

    /**
     * 配置对应数据库的映射的配置。
     *
     * @return 对应数据库配置model
     */
    public abstract DbConfigModel dbConfig();

    /**
     * 获取类型映射map
     *
     * @return 类型映射map
     */
    public abstract Map<String, IFiledConfigModel> getTypeConfigMap();

    /**
     * 是否支持 alter 在一行中 多个处理
     */
    public boolean isSupportAlterInLine() {
        return true;
    }

    /**
     * 获取修改字段的关键字
     */
    protected String getModifyKeyword() {
        return DbTrTypeConstant.OPT_MODIFY;
    }

    /**
     * 获取修改字段时 列名与类型之间的关键字（如 PostgreSQL 的 TYPE，DB2 的 SET DATA TYPE）
     */
    protected String getAlterTypeKeyword() {
        return "";
    }

    @Override
    public TrAbstractApi configProperties(Map<String, Object> properties) {
        this.properties = properties;
        return this;
    }

    @Override
    public String invertSql(String sql) {
        String upperCaseSql = sql.toUpperCase();
        for (Map.Entry<String, IFiledConfigModel> entry : typeConfigMap.entrySet()) {
            String dataType = entry.getKey();
            IFiledConfigModel value = entry.getValue();
            // NamingCase.toCamelCase()
            // NamingCase.toUnderlineCase()
        }
        return sql;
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

    @Override
    public String getAlterSql(String tableName, List<String> fieldList, DbTableInfo dbTableInfo, String optType) {
        boolean isAdd = DbTrTypeConstant.OPT_ADD.equalsIgnoreCase(optType);

        // 不支持单行多列修改时，每个字段生成独立的 ALTER TABLE 语句
        if (!isSupportAlterInLine() && !isAdd) {
            StringBuilder sql = new StringBuilder();
            for (String field : fieldList) {
                sql.append("ALTER TABLE ").append(tableName);
                sql.append(" ").append(getModifyKeyword()).append(" ");
                DbColumnInfoModel columnInfoModel = findColumnModel(dbTableInfo, field);
                String columnSql = wrapperAlterSql(columnInfoModel, false);
                sql.append(columnSql).append(";\n");
            }
            return sql.toString().trim();
        }

        StringBuilder sql = new StringBuilder();
        sql.append("ALTER TABLE ").append(tableName);
        for (String field : fieldList) {
            // MODIFY 或者 ADD
            if (isAdd) {
                sql.append(" ").append(DbTrTypeConstant.OPT_ADD);
                if (isAddWithColumn()) {
                    sql.append(" COLUMN ");
                } else {
                    sql.append(" ");
                }
            } else {
                sql.append(" ").append(getModifyKeyword()).append(" ");
            }
            DbColumnInfoModel columnInfoModel = findColumnModel(dbTableInfo, field);
            String columnSql = wrapperAlterSql(columnInfoModel, isAdd);
            sql.append(columnSql).append(",");
        }
        sql.deleteCharAt(sql.length() - 1);
        sql.append(";");
        return sql.toString();
    }

    private DbColumnInfoModel findColumnModel(DbTableInfo dbTableInfo, String field) {
        List<DbColumnInfoModel> columnInfo = dbTableInfo.getColumnInfo();
        DbColumnInfoModel columnInfoModel = columnInfo.stream().filter(item -> item.getColumnName().equalsIgnoreCase(field)).findFirst().orElse(null);
        if (columnInfoModel == null) {
            throw new DtException("字段未找到");
        }
        return columnInfoModel;
    }

    @Override
    public Long getFieldLength(Long fieldLength, String dataType) {
        return fieldLength;
    }

    /**
     * 组装字段sql
     */
    private String wrapperColumnSql(String tableName, DbTableInfo dbTableInfo, boolean primaryIndexFront) {
        // 获取基础配置
        DbConfigModel dbConfigModel = dbConfig();
        boolean showNull = dbConfigModel.isShowNull();
        Integer tableLengthLimit = dbConfigModel.getTableLengthLimit();

        // 获取信息
        List<DbColumnInfoModel> columnInfo = dbTableInfo.getColumnInfo();
        List<DbIndexModel> indexModels = dbTableInfo.getIndexModels();
        // 获取主键信息
        String primColumnName = "";
        String primColumnSql = "";
        if (indexModels != null) {
            DbIndexModel primIndexModel = indexModels.stream().filter(item -> DbTrConstant.PRIMARY.equals(item.getIndexName())).findFirst().orElse(null);
            if (primIndexModel == null) {
                LOGGER.warn("[DB-TR]未获取到表的主键数据");
            } else {
                primColumnName = primIndexModel.getColumnName();
                primColumnSql = getPrimColumnSql(primaryIndexFront, tableLengthLimit, tableName, primColumnName);
            }
        } else {
            LOGGER.warn("[DB-TR]索引获取失败");
        }

        // sql
        StringBuilder columnSql = new StringBuilder();
        for (DbColumnInfoModel model : columnInfo) {
            String columnName = model.getColumnName();
            String dataType = model.getDataType();
            Long dataLength = model.getDataLength();
            Boolean defaultValue = model.getDefaultValue();
            String isNullable = model.getIsNullable();
            String columnType = model.getColumnType();

            dataLength = getFieldLength(dataLength, dataType);

            // 大写 dataType
            dataType = dataType.toUpperCase();

            // 数据类型处理
            String iDataType = this.handleDataType(dataType);
            // 数据长度映射处理
            String dataLengthStr = this.handleDataLength(dataType, dataLength, columnType);

            // 组装sql
            columnSql.append(columnName).append(" ").append(iDataType);
            if (dataLengthStr != null && !dataLengthStr.isEmpty()) {
                columnSql.append("(").append(dataLengthStr).append(")");
            }
            if (columnName.equals(primColumnName)) {
                if (primaryIndexFront && !primColumnSql.isEmpty()) {
                    columnSql.append(primColumnSql);
                } else {
                    columnSql.append(" NOT NULL");
                }
            } else {
                if (DbTrIsEnum.trFlag(isNullable)) {
                    columnSql.append(" NOT NULL");
                } else if (showNull) {
                    columnSql.append(" NULL");
                }
                if (defaultValue != null) {
                    columnSql.append(" DEFAULT '").append(defaultValue).append("'");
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
     * 获取主键索引组装的sql
     */
    private String getPrimColumnSql(boolean primaryIndexFront, Integer tableLengthLimit, String tableName, String primColumnName) {
        String tableNamePk = tableName + "_PK";
        // 长度判断处理
        tableNamePk = tableLengthLimit != null ? handleTableNamePk(tableNamePk, tableLengthLimit) : tableNamePk;
        if (!primaryIndexFront) {
            // pk索引名称的缩略处理
            return ",CONSTRAINT " + tableNamePk + " PRIMARY KEY (" + primColumnName + ")";
        } else {
            return " PRIMARY KEY CONSTRAINT " + tableNamePk;
        }
    }

    /**
     * 处理字段长度数据
     */
    private String handleDataLength(String dataType, Long dataLength, String columnType) {
        String upperCaseColumnType = columnType.toUpperCase();
        boolean ignorePrecis = false;
        if (typeConfigMap.containsKey(dataType)) {
            IFiledConfigModel configModel = typeConfigMap.get(dataType);
            if (configModel.getTypeVal() != null) {
                // COLUMN_VAL_NO_HAVE: no length suffix needed
                return null;
            }
            ignorePrecis = configModel.isIgnorePrecis();
        }
        if (dataLength == null) {
            // 获取columnType括号中的数据
            Matcher matcher = COLUMN_TYPE_PATTERN.matcher(upperCaseColumnType);
            if (matcher.find()) {
                String val = matcher.group(1);
                // 若需要精度，则直接返回，不需要精度且包含 ， 则只返回第一个数
                if (!ignorePrecis && val.contains(",")) {
                    val = val.split(",")[0];
                }
                return val;
            }
            return null;
        }
        return dataLength + "";
    }

    /**
     * 处理数据类型
     */
    private String handleDataType(String dataType) {
        if (typeConfigMap.containsKey(dataType)) {
            IFiledConfigModel configModel = typeConfigMap.get(dataType);
            String type = configModel.getType();
            if (type == null || type.isEmpty()) {
                return dataType;
            }
            return type.toUpperCase();
        }
        return dataType;
    }

    /**
     * 处理字段pk索引名称 限制PK长度处理
     *
     * @param tableNamePk      表名 携带 _PK
     * @param tableLengthLimit 表名长度
     * @return 将携带PK的表名缩短到指定长度
     */
    private String handleTableNamePk(String tableNamePk, Integer tableLengthLimit) {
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
                if (!"PK".equalsIgnoreCase(str) && length > tableLengthLimit) {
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
     * ADD 时是否使用 COLUMN 关键字（Oracle、SQL Server 不使用）
     */
    public boolean isAddWithColumn() {
        return true;
    }

    /**
     * 组装 修改sql
     *
     * @param model 字段信息
     * @param isAdd 是否为ADD操作（ADD时不追加类型关键字）
     */
    private String wrapperAlterSql(DbColumnInfoModel model, boolean isAdd) {
        // 获取基础配置
        DbConfigModel dbConfigModel = dbConfig();
        boolean showNull = dbConfigModel.isShowNull();

        // sql
        StringBuilder columnSql = new StringBuilder();
        String columnName = model.getColumnName();
        String dataType = model.getDataType();
        Long dataLength = model.getDataLength();
        Boolean defaultValue = model.getDefaultValue();
        String isNullable = model.getIsNullable();
        String columnType = model.getColumnType();

        dataLength = getFieldLength(dataLength, dataType);

        // 大写 dataType
        dataType = dataType.toUpperCase();

        // 数据类型处理
        String iDataType = this.handleDataType(dataType);
        // 数据长度映射处理
        String dataLengthStr = this.handleDataLength(dataType, dataLength, columnType);

        // 组装sql
        columnSql.append(columnName).append(" ");
        // MODIFY时追加类型关键字（如 TYPE、SET DATA TYPE），ADD时不需要
        if (!isAdd) {
            String alterTypeKeyword = getAlterTypeKeyword();
            if (alterTypeKeyword != null && !alterTypeKeyword.isEmpty()) {
                columnSql.append(alterTypeKeyword);
            }
        }
        columnSql.append(iDataType);
        if (dataLengthStr != null && !dataLengthStr.isEmpty()) {
            columnSql.append("(").append(dataLengthStr).append(")");
        }
        if (DbTrIsEnum.trFlag(isNullable)) {
            columnSql.append(" NOT NULL");
        } else if (showNull) {
            columnSql.append(" NULL");
        }
        if (defaultValue != null) {
            columnSql.append(" DEFAULT '").append(defaultValue).append("'");
        }

        return columnSql.toString();
    }

}