package ${packagePath}.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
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
<%for(field in fieldInfos){%>

	public void set${field.upCamelField}(${field.fieldType} ${field.camelField}) {
		this.${field.camelField} = ${field.camelField};
	}

	public ${field.fieldType} get${field.upCamelField}() {
		return ${field.camelField};
	}
<%}%>
}