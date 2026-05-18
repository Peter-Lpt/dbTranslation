package ${packagePath}.db;

/**
 * ${tableComment} db常量
 */
public interface ${upCamelTableName}DbConst {

	String TABLE_NAME = "${tableName}";

<%for(field in fieldInfos){%>
	String ${field.upFieldNameUnder} = "${field.upFieldName}";
<%}%>

	String DB_ALL_PARAMS = "${allParams}";

}