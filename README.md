# logistics-backend

物流智能客服系统 · Spring Cloud 后端服务。负责运单、仓储、工单、客服会话、知识库等核心领域，提供统一的业务状态机、数据持久化与对外接口。

> 所属毕业设计：面向第三方物流的智能客服系统（山东大学）

## 技术栈

- Java 17+
- Spring Cloud（按域拆分：服务治理 / 配置 / 网关）
- Spring Boot
- Maven 多模块
- 开发期使用小型测试库，正式库另做 SQL 兼容与事务测试
- 单进程聚合入口 `logistics-lite`：开发时只起一个 JVM，业务逻辑共用，本地走内部接口；分布式走 HTTP

## 模块划分

| 领域服务 | 职责 |
| --- | --- |
| 运单服务 | 运单最新状态与轨迹 |
| 仓储服务 | 出入库记录 |
| 工单服务 | 工单状态机与确认记录（创建 → 定责 → 处理 → 理赔/补发 → 关闭） |
| 客服服务 | 会话维护、快捷回复 |
| 知识库服务 | 资料、版本及访问范围 |
| logistics-lite | 聚合启动入口，开发期单 JVM 运行 |

## 端口与启动

- 聚合 lite 入口端口：`8080`
- 各领域服务保留独立启动类；开发期通过 lite 聚合，只启动一个 JVM
- 启动器约定：`backend.cmd` 运行仓库根目录下 `target/logistics-lite.jar`，使用 lite 配置，初始堆 64 MiB、上限 384 MiB
- 构建时将聚合模块成品复制至 `target/logistics-lite.jar`
- 组件读取环境变量 `LOGISTICS_MODE=lite`

## 开发顺序与验收

1. 先写运单与工单状态机、客户和合同费率
2. 再接仓储、会话、知识库
3. 每个领域保留独立启动类，另建 lite 聚合入口
4. 业务逻辑共用，单进程走本地接口，分布式走 HTTP
5. 建议本地用小型测试库，正式库另做 SQL 兼容与事务测试

## 接口契约约定

- 基础字段：`requestId`、`waybillId`、`ticketId`、`status`、`updatedAt`、`errorCode`
- 建议项另带：`domain`、`action`、`sourceId`、条款版本、原文片段、人工修改内容和确认人
- 时间字段统一带时区
- AI 请求由后端绑定客户与知识域，服务端检索前强制过滤，禁止前端自行指定其他客户合同
- 建议在 `docs/` 维护版本化接口契约

## 仓库地址

- GitHub：`git@github.com:Vivian20041020/logistics-backend.git`

## 相关仓库

- [logistics-web](../logistics-web) — Vue 3 客服工作台 / 运营管理看板（5173）
- [logistics-miniprogram](../logistics-miniprogram) — 微信小程序客户端
- [logistics-ai](../logistics-ai) — AI 推理 / RAG / 多智能体服务（8100）
- [logistics-ocr](../logistics-ocr) — 面单 OCR 识别服务（8200）

## 提交规范

提交前必须排除：`.env`、密钥、内部地址、日志、面单照片、真实合同、模型权重及虚拟环境。
