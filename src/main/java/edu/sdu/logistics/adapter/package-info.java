/**
 * 接口适配层（Adapter）。
 *
 * <p>系统对外的入口与出口适配，负责协议转换，不写业务逻辑。
 *
 * <ul>
 *   <li>Controller：接收 HTTP 请求、参数校验（JSR-303）、DTO/VO 与领域对象的转换</li>
 *   <li>外部回调适配：接收小程序、前端、OCR/AI 服务的回调并转为内部用例调用</li>
 *   <li>入参出参对象（DTO / VO / Request / Response）放在本层按领域组织的子包中</li>
 * </ul>
 *
 * <p>依赖方向：adapter → application。本层只调用 application 层的应用服务，禁止直接操作领域对象或数据库。
 */
package edu.sdu.logistics.adapter;
