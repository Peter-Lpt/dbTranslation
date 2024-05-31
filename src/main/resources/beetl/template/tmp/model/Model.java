import java.io.Serializable;

/**
 * ${tableComment} db常量
 */
public class ${upCamelTableName}Model implements Serializable {

	private static final long serialVersionUID = -1;
<%for(field in fieldInfos){%>

	/**
	 * ${field.fieldComment}
	 */
	private ${field.fieldType} ${field.camelField};
<%}%>

}