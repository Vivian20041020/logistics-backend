# 数据库建表脚本

本目录统一存放 logistics 后端的手写 SQL 建表脚本，作为开发依据与论文材料。

## 约定

- 所有表结构变更均以手写 SQL 脚本形式提交，禁止仅依赖 ORM 自动建表。
- 文件名格式：`V{序号}_{描述}.sql`，序号三位递增，例如 `V001__create_waybill.sql`。
- 脚本须可重复执行（幂等）：建表用 `CREATE TABLE IF NOT EXISTS`，字段/索引变更用幂等语句。
- 库字符集统一 `utf8mb4`，排序规则 `utf8mb4_unicode_ci`。
- 初始化数据（枚举字典、基础配置）与表结构同目录，文件名前缀用 `D`，例如 `D001__init_dict.sql`。
- 后端连接配置见 `src/main/resources/application.properties`，使用项目专用账号 `logistics`（非 root）。
