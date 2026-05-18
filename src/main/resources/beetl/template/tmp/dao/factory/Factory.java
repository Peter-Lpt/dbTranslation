package ${packagePath}.dao.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.actionsoft.bpms.commons.database.DaoFactory;
import com.actionsoft.bpms.server.conf.server.AWSServerConf;
import com.actionsoft.bpms.util.ClassReflect;
import com.actionsoft.exception.AWSException;

<%for(table in tableInfos){%>
	<%if(packagePath != null) {%>
import ${packagePath}.dao.${table.upCamelTableName}Dao;
	<%}%>
<%}%>

public class ${unitUpCamelTableName}Factory extends DaoFactory {

	private static final Logger LOGGER = LoggerFactory.getLogger(${unitUpCamelTableName}Factory.class);

	private static final String DAO_ADAPTER_CLASSPATH = "${packagePath}.dao.adapter.";

<%for(table in tableInfos){%>
	public static String ${table.halfTableNameUnder}_ADAPTER = "${table.upCamelTableName}Adapter";
<%}%>
<%for(table in tableInfos){%>

	public static ${table.upCamelTableName}Dao create${table.upCamelTableName}Dao() {
		try {
			Class<?> c = ClassReflect.forName(DAO_ADAPTER_CLASSPATH + AWSServerConf.getDatabaseProvider() + "." + ${table.halfTableNameUnder}_ADAPTER, ${appConstant}.APP_ID);
			return (${table.upCamelTableName}Dao) create(c);
		} catch (ClassNotFoundException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AWSException(e);
		}
	}
<%}%>

}