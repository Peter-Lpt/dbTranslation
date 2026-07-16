# dbTranslation

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-1.8+-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.14-brightgreen.svg)](https://spring.io/projects/spring-boot)

数据库 DDL 转换工具 — 基于 Spring Boot，从 MySQL 表结构一键生成 12 种主流数据库的 CREATE TABLE / ALTER TABLE 语句，并支持代码模板生成。

## ✨ 功能

- **DDL 转换**：从 MySQL 读取表结构，自动生成目标数据库的建表语句
- **多数据库支持**：覆盖 Oracle、DB2、PostgreSQL、SQL Server、达梦 DM、人大金仓 KingBase、南大通用 GBase 等 12 种数据库
- **ALTER 语句生成**：支持 ADD / MODIFY 字段的 ALTER TABLE 语句转换
- **代码生成**：基于 Beetl 模板引擎，根据表结构生成 DAO / Model / Adapter 等代码
- **文件输出**：支持覆盖、追加、跳过三种写入模式
- **AI 增强**：集成阿里云 DashScope（通义千问），支持自然语言辅助

## 🗄️ 支持的数据库

| 数据库 | 标识符 | 说明 |
|--------|--------|------|
| MySQL | `mysql` | 源数据库（读取表结构） |
| Oracle | `oracle` | ✅ |
| DB2 | `db2` | ✅ |
| PostgreSQL | `postgresql` | ✅ |
| SQL Server | `sqlserver` | ✅ |
| 达梦 DM | `dm` | ✅ 国产数据库 |
| 人大金仓 KingBase | `kingbase` | ✅ 国产数据库 |
| 南大通用 GBase | `gbase` | ✅ 国产数据库 |
| 瀚高 HighGo | `highgo` | ✅ 国产数据库 |
| 神通 Oscar | `oscar` | ✅ 国产数据库 |
| Sybase | `sybase` | ✅ |
| Informix | `informix` | ✅ |

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 5.7+（作为源数据库）

### 安装与运行

```bash
# 克隆项目
git clone https://github.com/Peter-Lpt/dbTranslation.git
cd dbTranslation

# 修改数据库配置
vim src/main/resources/application.yml     # 配置 MySQL 连接信息
vim src/main/resources/application-dev.yml # 开发环境配置

# 编译运行
mvn clean package -P local
java -jar target/dbTranslation-1.0.jar
```

默认启动端口：`9011`

### 配置

`application.yml`:
```yaml
server:
  port: 9011
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/db_tr?useSSL=false&serverTimezone=UTC
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

## 📡 API 文档

### 数据库公共接口

#### 查询数据库列表
```
GET /dbCommon/queryDbList
```

#### 查询表列表
```
GET /dbCommon/queryTableList?dbName={数据库名}
```

### DDL 转换接口

#### 单表生成 CREATE SQL
```
GET /dbTr/queryCreateSql?dbName={数据库名}&tableName={表名}&dbType={目标数据库类型}
```

#### 单表生成 ALTER SQL
```
GET /dbTr/queryAlterSql?dbName={数据库名}&tableName={表名}&fields={字段名}&dbTypes={目标数据库类型}&optType={add|modify}
```

#### 批量生成 CREATE SQL
```
GET /dbTr/queryAllCreateSql?dbName={数据库名}&tableNames={表名1,表名2}
```

#### 生成 SQL 并写入文件
```
GET /dbTr/generateWriteDirSql?dbName={数据库名}&tableNames={表名}&dirPath={输出目录}&writeMode={cover|add|skip}&dbTypes={数据库类型}
```

#### 反转 SQL 并写入文件
```
GET /dbTr/invertSqlWriteDir?sql={SQL语句}&dirPath={输出目录}&writeMode={cover|add|skip}
```

### 代码生成接口

```
POST /dbGen/generateCode
Content-Type: application/json

{
  "dbName": "数据库名",
  "tableNames": "表名",
  "templateKey": "tmp",
  "packagePath": "com.example.demo",
  "removeSuffix": "前缀_",
  "dbTypes": ["mysql", "oracle"],
  "paramsInfo": {}
}
```

#### 下载生成代码
```
GET /dbGen/downloadZip?templateKey=tmp
```

## 📁 项目结构

```
src/main/java/com/qs/db/translation/
├── DbTranslationApplication.java  # 启动类
├── config/                         # 配置类（数据源、CORS、WebSocket、异常处理）
├── controller/                     # 控制器
├── db/
│   ├── constant/                   # 数据库类型常量、枚举
│   ├── context/                    # 转换策略上下文
│   │   ├── impl/                   # 12 种数据库实现
│   │   └── TrAbstractApi.java      # 抽象基类
│   ├── model/                      # 数据模型
│   └── util/                       # 工具类
├── exception/                      # 异常处理
├── gen/                            # 代码生成模块
│   ├── context/                    # 生成上下文
│   ├── rule/                       # 生成规则
│   └── util/                       # 生成工具
├── mapper/                         # MyBatis Mapper
├── model/                          # 响应模型
├── service/                        # 服务层
└── util/                           # 通用工具（DashScope AI 等）
```

## 🛠️ 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.6.14 | 基础框架 |
| MyBatis-Plus | 3.5.3.1 | ORM 框架 |
| Druid | 1.2.19 | 数据库连接池 |
| Beetl | 3.16.1 | 模板引擎（代码生成） |
| Fastjson | 2.0.26 | JSON 解析 |
| Hutool | 5.8.21 | 工具类库 |
| DashScope SDK | 2.15.1 | 阿里云 AI 集成 |
| Stanford CoreNLP | 4.5.7 | 自然语言处理 |
| Lombok | 1.18.26 | 代码简化 |

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📄 许可证

[MIT License](LICENSE) © 2024 青时