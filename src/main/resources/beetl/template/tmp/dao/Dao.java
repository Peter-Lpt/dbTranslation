import com.actionsoft.bpms.commons.database.RowMapper;
import com.actionsoft.bpms.commons.mvc.dao.DaoObject;
import com.actionsoft.bpms.util.DBSql;
import com.actionsoft.bpms.util.UUIDGener;
import com.actionsoft.bpms.util.UtilString;
import com.actionsoft.exception.AWSDataAccessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

import ${modelPath}.${upCamelTableName}Model;

import static ${packagePath}.constant.db.${upCamelTableName}DbConst.*;

/**
 * ${tableComment} dao
 */
public class ${upCamelTableName}Dao extends DaoObject<${upCamelTableName}Model> {

	private static final Logger LOGGER = LoggerFactory.getLogger(${upCamelTableName}Dao.class);

	@Override
	public int insert(${upCamelTableName}Model model) throws AWSDataAccessException {
		Map<String, Object> paramsMap = this.getModelParamsMap(model);
		String sql = DBSql.getInsertStatement(entityName(), paramsMap);
		return DBSql.update(sql, paramsMap);
	}

	@Override
	public int update(${upCamelTableName}Model model) throws AWSDataAccessException {
		if (UtilString.isEmpty(model.getId())) {
			throw new AWSDataAccessException("id不能为空");
		}
		Map<String, Object> paramsMap = this.getModelParamsMap(model);
		return update(model.getId(), paramsMap);
	}

	@Override
	public String entityName() {
		return TABLE_NAME;
	}

	@Override
	public RowMapper<${upCamelTableName}Model> rowMapper() {
		return (resultSet, i) -> {
		${upCamelTableName}Model model = new ${upCamelTableName}Model();
		<%for(field in fieldInfos){%>
				<%if(field.fieldType == "Integer") {%>
			model.set${field.upCamelField}(resultSet.getInt(${field.upFieldNameUnder}));
				<%} else {%>
			model.set${field.upCamelField}(resultSet.get${field.fieldType}(${field.upFieldNameUnder}));
				<%}%>
		<%}%>
			return model;
		};
	}

	/**
	 * 获取映射字段map
	 */
	private Map<String, Object> getModelParamsMap(${upCamelTableName}Model model) {
		Map<String, Object> paramsMap = new HashMap<>();
		if (UtilString.isEmpty(model.getId())) {
			model.setId(UUIDGener.getUUID());
		}
	<%for(field in fieldInfos){%>
		paramsMap.put(${field.upFieldNameUnder}, model.get${field.upCamelField}());
	<%}%>
		return paramsMap;
	}

	/**
	 * 获取列表数据
	 */
	public List<${upCamelTableName}Model> queryList() {
		String sql = "SELECT " + DB_ALL_PARAMS + " FROM " + entityName();
		return DBSql.query(sql, rowMapper());
	}
}