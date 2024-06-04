package com.qs.dbTranslation.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IORuntimeException;
import com.qs.dbTranslation.db.constant.DbTrWriteModeEnum;
import com.qs.dbTranslation.db.context.DbTrContext;
import com.qs.dbTranslation.db.context.DbTrStrategyApi;
import com.qs.dbTranslation.db.model.DbColumnInfoModel;
import com.qs.dbTranslation.db.model.DbIndexModel;
import com.qs.dbTranslation.db.model.DbTableInfo;
import com.qs.dbTranslation.db.util.DbTrUtil;
import com.qs.dbTranslation.mapper.DbTrMapper;
import com.qs.dbTranslation.service.DbTrService;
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

    @Override
    public String queryCreateSql(String dbName, String tableName, String dbType) {
        // 获取db表信息
        DbTableInfo dbTableInfo = getDbTableInfo(dbName, tableName);

        // 获取对应实现类
        DbTrStrategyApi dbTrStrategyApi = DbTrContext.dbTrStrategy(dbType);

        return dbTrStrategyApi.getCreateSql(tableName, dbTableInfo);
    }

    @Override
    public Map<String, String> queryAllCreateSql(String dbName, String tableNames) {
        List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
        tableList.removeIf(String::isEmpty);

        // 获取db表信息
        Map<String, DbTableInfo> infoMap = wrapperDbTableInfo(dbName, tableList);

        Map<String, String> result = new LinkedHashMap<>();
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
            result.put(entry.getKey(), createSql.toString());
            LOGGER.info("[DB-TR]sql转换，key：{}。转换[成功]", entry.getKey());
        }
        return result;
    }

    @Override
    public void generateWriteDirSql(String dbName, String tableNames, String dirPath, String writeMode) {
        List<String> tableList = new ArrayList<>(Arrays.asList(tableNames.split(",")));
        tableList.removeIf(String::isEmpty);
        // 获取db表信息
        Map<String, DbTableInfo> infoMap = wrapperDbTableInfo(dbName, tableList);

        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new RuntimeException("输入的文件夹创建失败");
        }
        DbTrWriteModeEnum writeModeEnum = DbTrWriteModeEnum.getInstants(writeMode);
        Map<String, DbTrStrategyApi> map = DbTrContext.getMap();
        for (Map.Entry<String, DbTrStrategyApi> entry : map.entrySet()) {
            String key = entry.getKey();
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
                throw new RuntimeException("文件处理[失败]");
            }
            LOGGER.info("[DB-TR]sql转换，key：{}，写入模式：{}。文件处理[成功]", key, writeModeEnum.getName());
        }
    }

    @Override
    public void invertSqlWriteDir(String sql, String dirPath, String writeMode) {
        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new RuntimeException("输入的文件夹创建失败");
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
                throw new RuntimeException("文件处理[失败]");
            }
            LOGGER.info("[DB-TR]sql转换，key：{}，写入模式：{}。文件处理[成功]", key, writeModeEnum.getName());
        }

    }

    @Override
    public void invertSqlWriteDirByDbType(String sql, String dirPath, String writeMode, String dbType) {
        File file = FileUtil.mkdir(dirPath);
        if (file == null) {
            throw new RuntimeException("输入的文件夹创建失败");
        }
        DbTrWriteModeEnum writeModeEnum = DbTrWriteModeEnum.getInstants(writeMode);
        DbTrStrategyApi api = DbTrContext.getStrategyApi(dbType);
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
            throw new RuntimeException("文件处理[失败]");
        }
    }

    /**
     * 获取表信息
     */
    @Deprecated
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

    /**
     * 查询全部数据并组装
     */
    private Map<String, DbTableInfo> wrapperDbTableInfo(String dbName, List<String> tableList) {
        // 获取列表信息
        List<DbColumnInfoModel> columnInfo = dbTrMapper.getColumnInfoByTableList(dbName, tableList);
        // tableAndModelMap
        List<DbIndexModel> indexModels = dbTrMapper.getIndexInfoByTableList(dbName, tableList);
        return DbTrUtil.wrapperDbInfoToMap(tableList, columnInfo, indexModels, null);
    }

}
