/**
 * ${tableComment} db常量
 */
public interface ${upCamelTableName}DbConst {

	String TABLE_NAME = "${tableName}";

<%for(field in fieldInfos){%>
	String ${field.upFieldNameUnder} = "${field.upFieldName}";
<%}%>

	String ALL_PARAMS = "${allParams}"

}