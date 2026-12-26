/**
 * 领域层（Domain）—— 核心业务规则所在，纯业务、不依赖任何框架。
 *
 * <p>本层不依赖 Spring、不依赖数据库、不依赖外部服务，是系统最稳定、最该被单元测试覆盖的部分。
 *
 * <ul>
 *   <li>聚合根（Aggregate Root）：如 Ticket、Waybill，封装状态与行为，保证业务不变量</li>
 *   <li>实体（Entity）与值对象（Value Object）：如 TicketStatus、Money</li>
 *   <li>领域服务（Domain Service）：跨聚合的业务逻辑，如 TicketStateMachine 状态机</li>
 *   <li>领域事件（Domain Event）：状态变更后发布的事件</li>
 *   <li>仓储接口（Repository Interface）：如 TicketRepository，接口定义在此，实现在 infrastructure 层</li>
 * </ul>
 *
 * <p>依赖方向：domain 不依赖任何其他层。状态迁移校验、前置状态判断等业务规则必须落在本层。
 */
package edu.sdu.logistics.domain;
