package com.qs.dbTranslation.db.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 表信息model
 *
 * @author qs
 */
@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class DbTableInfo {

	/**
	 * 列信息
	 */
	private List<DbColumnInfoModel> columnInfo;

	/**
	 * 索引信息
	 */
	private List<DbIndexModel> indexModels;

}
