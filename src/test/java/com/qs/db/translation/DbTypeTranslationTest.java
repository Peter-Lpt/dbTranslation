package com.qs.db.translation;

import com.qs.db.translation.db.context.DbTrContext;
import com.qs.db.translation.db.context.TrAbstractApi;
import com.qs.db.translation.db.model.DbColumnInfoModel;
import com.qs.db.translation.db.model.DbIndexModel;
import com.qs.db.translation.db.model.DbTableInfo;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * 各数据库 SQL 翻译生成测试
 */
public class DbTypeTranslationTest {

    private DbTableInfo createTestTableInfo() {
        List<DbColumnInfoModel> columns = Arrays.asList(
                newColumn("id", "int", null, "NO", null),
                newColumn("name", "varchar", 100L, "YES", null),
                newColumn("age", "tinyint", null, "YES", null),
                newColumn("salary", "decimal", 10L, "YES", null),
                newColumn("description", "text", null, "YES", null),
                newColumn("is_active", "boolean", null, "YES", null),
                newColumn("created_at", "datetime", null, "YES", null),
                newColumn("data", "blob", null, "YES", null)
        );
        DbIndexModel pk = new DbIndexModel();
        pk.setIndexName("PRIMARY");
        pk.setColumnName("id");
        return new DbTableInfo(columns, Arrays.asList(pk), null);
    }

    private DbColumnInfoModel newColumn(String name, String dataType, Long dataLength, String isNullable, Boolean defaultValue) {
        DbColumnInfoModel m = new DbColumnInfoModel();
        m.setColumnName(name);
        m.setDataType(dataType);
        m.setDataLength(dataLength);
        m.setIsNullable(isNullable);
        m.setDefaultValue(defaultValue);
        m.setColumnType(dataType + (dataLength != null ? "(" + dataLength + ")" : ""));
        return m;
    }

    // ---- 测试各数据库 CREATE TABLE 语句是否包含正确的类型 ----

    @Test
    public void test_mysql_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("mysql");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("MySQL: " + sql);
        assertTrue("Should contain INT", sql.contains("INT"));
        assertTrue("Should contain VARCHAR(100)", sql.contains("VARCHAR(100)"));
        assertTrue("Should contain PRIMARY KEY", sql.contains("PRIMARY KEY"));
    }

    @Test
    public void test_oracle_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("oracle");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("Oracle: " + sql);
        assertTrue("Should contain NVARCHAR2", sql.contains("NVARCHAR2"));
        assertTrue("Should contain NUMBER", sql.contains("NUMBER"));
        assertTrue("Should contain CLOB", sql.contains("CLOB"));
        assertTrue("Should not contain BOOLEAN", !sql.toUpperCase().contains("BOOLEAN"));
    }

    @Test
    public void test_postgresql_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("postgresql");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("PostgreSQL: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain SMALLINT", sql.contains("SMALLINT"));
        assertTrue("Should contain BOOLEAN", sql.contains("BOOLEAN"));
        assertTrue("Should contain BYTEA", sql.contains("BYTEA"));
    }

    @Test
    public void test_sqlserver_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("sqlserver");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("SQLServer: " + sql);
        assertTrue("Should contain NVARCHAR", sql.contains("NVARCHAR"));
        assertTrue("Should contain INT", sql.contains("INT"));
        assertTrue("Should contain BIT", sql.contains("BIT"));
        assertTrue("Should contain DATETIME", sql.contains("DATETIME"));
        assertTrue("Should contain VARBINARY", sql.contains("VARBINARY"));
    }

    @Test
    public void test_db2_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("db2");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("DB2: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain SMALLINT", sql.contains("SMALLINT"));
        assertTrue("Should contain CLOB", sql.contains("CLOB"));
    }

    @Test
    public void test_dm_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("dm");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("DM: " + sql);
        assertTrue("Should contain NUMBER", sql.contains("NUMBER"));
        assertTrue("Should contain VARCHAR2", sql.contains("VARCHAR2"));
        assertTrue("Should contain CLOB", sql.contains("CLOB"));
        assertTrue("Should contain BLOB", sql.contains("BLOB"));
    }

    @Test
    public void test_oscar_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("oscar");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("Oscar: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain SMALLINT", sql.contains("SMALLINT"));
        assertTrue("Should not contain TINYINT", !sql.toUpperCase().contains("TINYINT"));
    }

    @Test
    public void test_kingbase_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("kingbase");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("KingBase: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain BOOLEAN", sql.contains("BOOLEAN"));
        assertTrue("Should contain BYTEA", sql.contains("BYTEA"));
    }

    @Test
    public void test_highgo_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("highgo");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("HighGo: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain BOOLEAN", sql.contains("BOOLEAN"));
    }

    @Test
    public void test_gbase_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("gbase");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("GBase: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain SMALLINT", sql.contains("SMALLINT"));
    }

    @Test
    public void test_sybase_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("sybase");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("Sybase: " + sql);
        assertTrue("Should contain INT", sql.contains("INT"));
        assertTrue("Should contain NVARCHAR", sql.contains("NVARCHAR"));
        assertTrue("Should contain NUMERIC", sql.contains("NUMERIC"));
        assertTrue("Should contain IMAGE", sql.contains("IMAGE"));
    }

    @Test
    public void test_informix_create() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("informix");
        String sql = api.getCreateSql("test_table", createTestTableInfo());
        System.out.println("Informix: " + sql);
        assertTrue("Should contain INTEGER", sql.contains("INTEGER"));
        assertTrue("Should contain SMALLINT", sql.contains("SMALLINT"));
        assertTrue("Should contain BYTE", sql.contains("BYTE"));
    }

    // ---- 测试 ALTER ADD 语法差异 ----

    @Test
    public void test_mysql_alter_add() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("mysql");
        String sql = api.getAlterSql("test_table", Arrays.asList("name"), createTestTableInfo(), "ADD");
        assertTrue("MySQL should use ADD COLUMN", sql.contains("ADD COLUMN"));
    }

    @Test
    public void test_oracle_alter_add() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("oracle");
        String sql = api.getAlterSql("test_table", Arrays.asList("name"), createTestTableInfo(), "ADD");
        assertTrue("Oracle should NOT use ADD COLUMN", sql.contains("ADD ") && !sql.contains("ADD COLUMN"));
    }

    @Test
    public void test_sqlserver_alter_add() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("sqlserver");
        String sql = api.getAlterSql("test_table", Arrays.asList("name"), createTestTableInfo(), "ADD");
        assertTrue("SQLServer should NOT use ADD COLUMN", sql.contains("ADD ") && !sql.contains("ADD COLUMN"));
    }

    @Test
    public void test_postgresql_alter_add() {
        TrAbstractApi api = (TrAbstractApi) DbTrContext.getStrategyApi("postgresql");
        String sql = api.getAlterSql("test_table", Arrays.asList("name"), createTestTableInfo(), "ADD");
        assertTrue("PostgreSQL should use ADD COLUMN", sql.contains("ADD COLUMN"));
    }
}
