/**
 * 基础设施层（Infrastructure）。
 *
 * <p>技术实现细节，为 domain 与 application 层提供支撑。
 *
 * <ul>
 *   <li>仓储实现（Repository Impl）：用 MyBatis / JPA 实现 domain 层定义的仓储接口，负责持久化</li>
 *   <li>数据库配置：数据源、事务管理器、Mapper 扫描</li>
 *   <li>外部网关（Gateway）：调用 logistics-ai（8100）、logistics-ocr（8200）等外部服务的 HTTP 客户端</li>
 *   <li>消息队列、缓存、文件存储等技术组件的接入</li>
 * </ul>
 *
 * <p>依赖方向：infrastructure → domain（实现其接口）。本层是唯一可以直接写 SQL、发起外部 HTTP 调用的层。
 */
package edu.sdu.logistics.infrastructure;
