# AGENTS.md — logistics-backend

本文件是本仓库的 AI 协作规则。在生成本仓库代码前，请先阅读本文件与 `README.md`。

## 1. 项目定位
物流智能客服系统的 Spring Cloud 后端。负责运单、仓储、工单、客服会话、知识库等核心领域，提供统一业务状态机、数据持久化与对外接口。开发期通过 `logistics-lite` 聚合入口单 JVM 运行。

## 2. 技术栈与版本
- Java 17+
- Spring Boot + Spring Cloud
- Maven 多模块
- 端口：lite 聚合入口 `8080`
- 启动器约定：`backend.cmd` 运行 `target/logistics-lite.jar`，初始堆 64 MiB / 上限 384 MiB
- 环境变量：`LOGISTICS_MODE=lite`

## 3. 架构与模块边界
按领域拆分独立服务，每个领域保留独立启动类；另建 `logistics-lite` 聚合入口，开发期只起一个 JVM。业务逻辑共用，单进程走内部接口，分布式走 HTTP。

| 领域 | 职责 |
| --- | --- |
| 运单服务 | 运单最新状态与轨迹 |
| 仓储服务 | 出入库记录 |
| 工单服务 | 工单状态机与确认记录（创建 → 定责 → 处理 → 理赔/补发 → 关闭） |
| 客服服务 | 会话维护、快捷回复 |
| 知识库服务 | 资料、版本及访问范围 |

### 代码分层（DDD 四层）

每个领域模块内部按 DDD 四层组织，依赖方向为 `adapter → application → domain ← infrastructure`；**领域层不依赖任何框架与外部资源**，是最稳定、最该被单元测试覆盖的部分。各层详细说明见对应包下的 `package-info.java`。

| 层 | 包 | 职责 |
| --- | --- | --- |
| 接口适配层 adapter | `edu.sdu.logistics.adapter` | Controller、外部回调适配、DTO/VO 转换、参数校验（JSR-303）；只调用 application，不写业务逻辑 |
| 应用层 application | `edu.sdu.logistics.application` | 用例编排、事务边界、幂等控制、权限校验；协调领域对象完成用例，不含领域规则 |
| 领域层 domain | `edu.sdu.logistics.domain` | 聚合根、值对象、领域服务（状态机）、领域事件、仓储接口；纯业务，不依赖 Spring/数据库 |
| 基础设施层 infrastructure | `edu.sdu.logistics.infrastructure` | 仓储实现（持久化）、数据库配置、外部网关（ai/ocr）、消息队列/缓存接入 |

## 4. 代码与命名规范
- 包名：`edu.sdu.logistics.<layer>.<domain>...`（如 `edu.sdu.logistics.domain.ticket`）
- 分层采用 DDD 四层：`adapter` / `application` / `domain` / `infrastructure`，职责与依赖方向见第 3 节
- 工单状态机用枚举 + 状态迁移校验，**禁止在 controller / adapter 直接改状态**
- 状态迁移必须校验前置状态，非法迁移返回明确 `errorCode`
- 时间字段统一带时区，序列化为 ISO-8601
- 重复提交需做幂等保护（requestId 去重）

## 5. 接口契约
- 基础字段：`requestId`、`waybillId`、`ticketId`、`status`、`updatedAt`、`errorCode`
- 建议项另带：`domain`、`action`、`sourceId`、条款版本、原文片段、人工修改内容、确认人
- 契约文档维护在 `docs/`，版本化管理
- **AI 请求由后端绑定客户与知识域，服务端检索前强制过滤，禁止前端自行指定其他客户合同**

## 6. 开发顺序与验收
1. 运单与工单状态机、客户和合同费率
2. 仓储、会话、知识库
3. lite 聚合入口
4. 本地用小型测试库，正式库另做 SQL 兼容与事务测试

验收标准：创建、查询、状态校验、重复请求测试通过；保存测试日志。

## 7. 跨仓协作
- `logistics-web`（5173）通过 Vite 代理 `/api` 调用本服务
- `logistics-miniprogram` 调用本服务
- `logistics-ai`（8100）由本服务发起任务并保存结果（建议只用 LangGraph 编排，避免两套编排）
- `logistics-ocr`（8200）的识别结果由本服务校验并关联运单

## 8. 禁止事项 / 红线
- 禁止前端绕过后端直接指定其他客户合同
- 禁止让 OCR 结果直接判定破损责任（OCR 只做关联）
- 禁止在未校验前置状态的情况下推进工单
- 禁止关闭后的工单再次推进；禁止重复点击导致重复赔付

## 9. 提交前检查
- 相关单元测试通过
- `.env` / 密钥 / 日志 / 面单照片 / 真实合同未被跟踪
- 接口字段符合第 5 节契约
