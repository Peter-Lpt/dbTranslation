public interface ${shortTableName}DbConst {

	String TABLE_NAME = "${tableName}";

<%for(field in fieldInfo){%>
	String ${field.upFieldNameUnder} = "${field.upFieldName}";
<%}%>

	String ALL_PARAMS = "${allParams}"

}