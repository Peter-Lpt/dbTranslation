package com.qs.dbTranslation.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import com.qs.dbTranslation.model.DbColumnInfoModel;

/**
 * DB mapper映射
 *
 * @author qs
 */
@Mapper
@Component
public interface DbTrMapper {

	/**
	 * 获取表列信息集合
	 *
	 * @param tableName 表名
	 * @return 列信息 DbColumnInfoModel
	 */
	List<DbColumnInfoModel> getColumnInfo(@Param("tableName") String tableName);

}
