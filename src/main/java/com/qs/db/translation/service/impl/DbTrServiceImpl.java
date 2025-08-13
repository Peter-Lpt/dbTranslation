package com.qs.db.translation.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IORuntimeException;
import cn.hutool.core.util.StrUtil;
import com.qs.db.translation.db.constant.DbTrWriteModeEnum;
import com.qs.db.translation.db.context.DbTrContext;
import com.qs.db.translation.db.context.DbTrStrategyApi;
import com.qs.db.translation.db.model.DbColumnInfoModel;
import com.qs.db.translation.db.model.DbIndexModel;
import com.qs.db.translation.db.model.DbTableInfo;
import com.qs.db.translation.db.model.DbTrSqlResponse;
import com.qs.db.translation.exception.DtException;
import com.qs.db.translation.mapper.DbCommonMapper;
import com.qs.db.translation.mapper.DbTrMapper;
import com.qs.db.translation.model.DataResponse;
import com.qs.db.translation.model.SuccessResponse;
import com.qs.db.translation.service.DbTrService;
import com.qs.db.translation.util.DbUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.util.*;

/**
 * DB 服务实现类
 *
 * @author qs
 */
@Service
public class DbTrServiceImpl implements DbTrService {

    public static final Logger LOGGER = LoggerFactory.getLogger(DbTrServiceImpl.class);

    @Resource
    private DbTrMapper dbTrMapper;

    @Resource
    private DbCommonMapper dbCommonMapper;

    @Override
    public String queryCreateSql(String dbName, String tableName, String dbType) {
        // 获取db表信息
        DbTableInfo dbTableInfo = getDbTableInfo(dbName, tableName);

        // 获取对应实现类
        DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

        return dbTrStrategyApi.getCreateSql(tableName, dbTableInfo);
    }

    @Override
    public DataResponse queryAlterSql(String dbName, String tableName, String fields, String dbTypes, String optType) {
        // 获取db表信息
        DbTableInfo dbTableInfo = getDbTableInfo(dbName, tableName);

        List<String> fieldList = new ArrayList<>(Arrays.asList(fields.split(",")));

        Map<String, List<String>> map = new HashMap<>();
        for (String dbType : dbTypes.split(",")) {
            // 获取对应实现类
            DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);
            List<String> list = dbTrStrategyApi.getAlterSql(tableName, fieldList, dbTableInfo, optType);
            map.put(dbType, list);
        }
        return new SuccessResponse(map);
    }

    @Override
    public List<DbTrSqlResponse> queryAllCreateSql(String dbName, String tableNames) {
        List<String> tableList = DbUtil.getTableNameList(tableNames);

        // 获取db表信息
        Map<String, DbTableInfo> infoMap = DbUtil.wrapperDbTableInfo(dbTrMapper, dbCommonMapper, dbName, tableList);
        List<DbTrSqlResponse> list = new ArrayList<>();
        // 获取全部的实现映射
        Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
        for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
            DbTrStrategyApi value = entry.getValue();
            if (value == null) {
                continue;
            }
            StringBuilder createSql = new StringBuilder();
            for (String table : tableList) {
                createSql.append(value.getCreateSql(table, infoMap.get(table))).append(";\n");
            }
            createSql.delete(createSql.length() - 1, createSql.length());
            DbTrSqlResponse response = new DbTrSqlResponse(entry.getKey(), createSql.toString());
            list.add(response);
            LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", entry.getKey());
        }
        return list;
    }

    @Override
    public void generateWriteDirSql(String dbName, String tableNames, String dirPath, String writeMode, String dbTypes) {
        List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
        List<String> dbTypeList = new ArrayList<>();
        if (StrUtil.isNotEmpty(dbTypes)) {
            dbTypeList = new ArrayList<>(Arrays.asList(dbTypes.split(",")));
        }
        tableList.removeIf(String::isEmpty);
        // 获取db表信息
        Map<String, DbTableInfo> infoMap = DbUtil.wrapperDbTableInfo(dbTrMapper, dbCommonMapper, dbName, tableList);

        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new DtException("输入的文件夹创建失败");
        }
        DbTrWriteModeEnum writeModeEnum = DbTrWriteModeEnum.getInstants(writeMode);
        Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
        for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
            String key = entry.getKey();
            // 若不为空 则限制处理的类型
            if (!dbTypeList.isEmpty() && !dbTypeList.contains(key)) {
                continue;
            }
            DbTrStrategyApi value = entry.getValue();
            if (value == null) {
                continue;
            }
            StringBuilder createSql = new StringBuilder();
            for (String table : tableList) {
                createSql.append(value.getCreateSql(table, infoMap.get(table))).append(";\n");
            }
            try {
                // 输出文件
                File outFile = new File(dirPath, key + ".sql");
                if (outFile.exists()) {
                    if (DbTrWriteModeEnum.COVER == writeModeEnum) {
                        FileUtil.writeUtf8String(createSql.toString(), outFile);
                    } else if (DbTrWriteModeEnum.ADD == writeModeEnum) {
                        String oldContent = FileUtil.readUtf8String(outFile);
                        FileUtil.writeUtf8String(oldContent + "\n" + createSql.toString(), outFile);
                    } else {
                        LOGGER.warn("[DB-TR]sql转换，key：{}，处理模式：{}，文件路径：{}，请检查路径下文件是否存在。转换[跳过]", key, writeModeEnum.getName(), outFile.getPath());
                        continue;
                    }
                } else {
                    FileUtil.writeUtf8String(createSql.toString(), outFile);
                }
            } catch (IORuntimeException e) {
                LOGGER.error("[DB-TR]文件处理[失败]，key：{}", key, e);
                throw new DtException("文件处理[失败]");
            }
            LOGGER.info("[DB-TR]sql转换，key：{}，写入模式：{}。文件处理[成功]", key, writeModeEnum.getName());
        }
    }

    @Override
    public void invertSqlWriteDir(String sql, String dirPath, String writeMode) {
        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new DtException("输入的文件夹创建失败");
        }
        DbTrWriteModeEnum writeModeEnum = DbTrWriteModeEnum.getInstants(writeMode);
        Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
        for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
            String key = entry.getKey();
            DbTrStrategyApi value = entry.getValue();
            if (value == null) {
                continue;
            }
            String outSql = value.invertSql(sql);
            try {
                // 输出文件
                File outFile = new File(dirPath, key + ".sql");
                if (outFile.exists()) {
                    if (DbTrWriteModeEnum.COVER == writeModeEnum) {
                        FileUtil.writeUtf8String(outSql, outFile);
                    } else if (DbTrWriteModeEnum.ADD == writeModeEnum) {
                        String oldContent = FileUtil.readUtf8String(outFile);
                        FileUtil.writeUtf8String(oldContent + "\n" + outSql, outFile);
                    } else {
                        LOGGER.warn("[DB-TR]sql转换，key：{}，处理模式：{}，文件路径：{}，请检查路径下文件是否存在。转换[跳过]", key, writeModeEnum.getName(), outFile.getPath());
                        continue;
                    }
                } else {
                    FileUtil.writeUtf8String(outSql, outFile);
                }
            } catch (IORuntimeException e) {
                LOGGER.error("[DB-TR]文件处理[失败]，key：{}", key, e);
                throw new DtException("文件处理[失败]");
            }
            LOGGER.info("[DB-TR]sql转换，key：{}，写入模式：{}。文件处理[成功]", key, writeModeEnum.getName());
        }

    }

    @Override
    public void invertSqlWriteDirByDbType(String sql, String dirPath, String writeMode, String dbType) {
        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new DtException("输入的文件夹创建失败");
        }
        DbTrWriteModeEnum writeModeEnum = DbTrWriteModeEnum.getInstants(writeMode);
        DbTrStrategyApi api = DbTrContext.getStrategyApi(dbType);
        if (api == null) {
            throw new DtException("未找到对应实现，key：" + dbType);
        }
        String outSql = api.invertSql(sql);
        try {
            // 输出文件
            File outFile = new File(dirPath, dbType + ".sql");
            if (outFile.exists()) {
                if (DbTrWriteModeEnum.COVER == writeModeEnum) {
                    FileUtil.writeUtf8String(outSql, outFile);
                } else if (DbTrWriteModeEnum.ADD == writeModeEnum) {
                    String oldContent = FileUtil.readUtf8String(outFile);
                    FileUtil.writeUtf8String(oldContent + "\n" + outSql, outFile);
                } else {
                    LOGGER.warn("[DB-TR]sql转换，dbType：{}，处理模式：{}，文件路径：{}，请检查路径下文件是否存在。转换[跳过]", dbType, writeModeEnum.getName(), outFile.getPath());
                }
            } else {
                FileUtil.writeUtf8String(outSql, outFile);
            }
        } catch (IORuntimeException e) {
            LOGGER.error("[DB-TR]文件处理[失败]，dbType：{}", dbType, e);
            throw new DtException("文件处理[失败]");
        }
    }

    /**
     * 获取表信息
     */
    private DbTableInfo getDbTableInfo(String dbName, String tableName) {
        // 获取列表信息
        List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfo(dbName, tableName);
        // 获取表索引
        List<DbIndexModel> indexModels = dbTrMapper.getIndexInfo(dbName, tableName);
        // [暂时不做外键的处理]
        DbTableInfo dbTableInfo = new DbTableInfo();
        dbTableInfo.setColumnInfo(columnInfo);
        dbTableInfo.setIndexModels(indexModels);
        return dbTableInfo;
    }

}
