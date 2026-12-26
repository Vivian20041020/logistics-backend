/**
 * 应用层（Application）。
 *
 * <p>用例编排与事务边界，负责把一个完整业务用例跑通，但不包含领域规则。
 *
 * <ul>
 *   <li>ApplicationService：协调多个领域对象 / 领域服务完成一次用例（如创建工单、推进状态）</li>
 *   <li>事务边界：在本层开启与提交事务（@Transactional）</li>
 *   <li>横切关注点：幂等控制（requestId 去重）、权限校验、用例级日志</li>
 *   <li>Command / Query 对象：应用服务的入参</li>
 * </ul>
 *
 * <p>依赖方向：application → domain。本层调用 domain 层的聚合根与领域服务，不直接写 SQL 或访问外部网关。
 */
package edu.sdu.logistics.application;
