package com.itheima;
/**
 * ============================================================================
 * HTTP 状态码（Status Code）核心概念笔记
 * ============================================================================
 *
 * 【零、概念纠正】
 * 这些数字叫“HTTP 状态码(Status Code)”，位于 HTTP 响应的【状态行】中
 * （如：HTTP/1.1 200 OK），不是响应体(Response Body)。
 * 响应体是后端返回的具体数据（如 JSON / 你项目里的 Result 对象）。
 * 状态码为 3 位数字，第一位数字代表大类。
 *
 *
 * 【一、五大分类总览】
 * | 开头 | 类别           | 含义                         | 记忆           |
 * |------|----------------|------------------------------|----------------|
 * | 1xx  | 信息性状态码   | 请求已接收，继续处理         | 少见，协议层面 |
 * | 2xx  | 成功           | 请求正常处理完成             | 成功           |
 * | 3xx  | 重定向         | 需要进一步操作/跳转          | 搬家           |
 * | 4xx  | 客户端错误     | 你的请求有问题（请求方问题） | 你错了         |
 * | 5xx  | 服务端错误     | 后端代码/服务器挂了          | 我错了         |
 *
 *
 * 【二、常见状态码详解】
 *
 * 1. 2xx 成功
 *    - 200 OK             ：请求成功，最常用（如 Apifox 调 PUT /depts 成功）
 *    - 201 Created        ：创建成功（如 POST 新增部门后返回）
 *    - 204 No Content     ：成功但无返回内容（如 DELETE 删除成功）
 *
 * 2. 3xx 重定向
 *    - 301 Moved Permanently：永久重定向（换域名）
 *    - 302 Found            ：临时重定向（如未登录跳转登录页）
 *    - 304 Not Modified     ：资源未修改，用缓存
 *
 * 3. 4xx 客户端错误（请求方问题）
 *    - 400 Bad Request           ：参数格式不对（JSON 写错、缺必填参数）
 *    - 401 Unauthorized          ：未登录 / 身份未认证
 *    - 403 Forbidden             ：已登录但没权限访问
 *    - 404 Not Found             ：路径不存在（如 /dept 与后端 /depts 不一致）
 *    - 405 Method Not Allowed    ：路径对，请求方式不对（后端 @PostMapping，你用了 GET/PUT）
 *    - 415 Unsupported Media Type：Content-Type 不对
 *                                  （后端要 JSON，你传了 form-data）
 *
 * 4. 5xx 服务端错误（后端问题）
 *    - 500 Internal Server Error ：后端抛异常（空指针、SQL错、未捕获异常）
 *    - 502 Bad Gateway           ：网关收到无效响应（后端没启动等）
 *    - 503 Service Unavailable   ：服务暂时不可用（过载、维护中）
 *    - 504 Gateway Timeout       ：网关等待后端响应超时
 *
 *
 * 【三、结合 qk-management 项目的常见排查】
 * - 404：检查 DeptController 映射路径(@RequestMapping("/depts"))，
 *      Apifox 是否拼成 http://localhost:8080/depts
 * - 405：Apifox 选的是 PUT，后端是否有 @PutMapping
 * - 400/415：Apifox Body 是否选 JSON，字段名是否和 Dept 实体对应
 * - 500：看 IDEA 控制台异常栈，常见为 SQL字段不对应、
 *      application.yml 数据源错、MyBatis 没配好
 * - ENOTFOUND：不是 HTTP 状态码，是请求没发出去（URL/域名解析失败）
 *
 *
 * 【四、区分“HTTP 状态码”与“业务状态码”】
 * - HTTP 状态码：HTTP 协议层（200、404、500）
 * - 业务状态码：后端自定义 Result 里的 code（如成功 code=1，失败 code=0）
 *   放在响应体 JSON 里，不是协议层的状态码。
 *
 *
 * 【五、一句话记忆】
 * 4xx 先查自己请求，5xx 去看后端控制台报错。
 * ============================================================================
 */
public class HttpAgreement {
}
