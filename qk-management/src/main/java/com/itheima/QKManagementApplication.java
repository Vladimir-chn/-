package com.itheima;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QKManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(QKManagementApplication.class,args);
    }
}
/**
 * ============================================================================
 * Spring / Spring Boot / IoC 容器 核心概念笔记
 * ============================================================================
 *
 * 【一、IoC 容器是什么？】
 * 1. 概念：
 *    - IoC = Inversion of Control（控制反转）
 *    - IoC 容器 = 管理对象（Bean）创建、依赖注入和生命周期的“大管家”
 *
 * 2. 传统写法（没有 IoC）：
 *    DeptService deptService = new DeptServiceImpl();
 *    DeptMapper deptMapper = new DeptMapperImpl();
 *    // 对象创建、依赖组装全由程序员手动控制
 *
 * 3. IoC 写法（有容器）：
 *    @RestController
 *    public class DeptController {
 *        @Autowired // 容器自动把 DeptService 注入进来，不用自己 new
 *        private DeptService deptService;
 *    }
 *    // 控制权从“程序员代码”反转到了“容器”
 *
 * 4. 在当前项目(qk-management)中的体现：
 *    - @RestController DeptController  -> 容器创建
 *    - @Service DeptServiceImpl        -> 容器创建
 *    - @Mapper DeptMapper(接口)        -> MyBatis 生成代理对象后交给容器
 *    - 被容器管理的对象统称为 Bean
 *    - 容器本身在 Spring 中通常就是 ApplicationContext
 *
 *
 * 【二、Spring、Spring Boot、Spring 容器的关系】
 * 一句话总结：
 *    Spring 容器是 Spring 框架的核心；
 *    Spring Boot 是让 Spring 更好用的脚手架。
 *
 * 1. 层级关系：
 *    Spring Boot（脚手架：自动配置、内嵌Tomcat、起步依赖）
 *       └── 基于 Spring Framework（Spring 框架）
 *              └── 核心：IoC 容器（ApplicationContext / BeanFactory）
 *                     └── 里面装着各种 Bean（Controller、Service、Mapper）
 *
 * 2. 角色对比：
 *    - Spring 容器(IoC容器)：对象管理器，创建 Bean、依赖注入、管理生命周期
 *    - Spring Framework   ：基础框架，提供 IoC、AOP、事务、MVC 等能力
 *    - Spring Boot        ：快速开发脚手架，自动配置、起步依赖、内嵌服务器；
 *                           底层运行的依然是 Spring 容器
 *
 * 3. 启动类对应关系：
 *    QKManagementApplication 上的 @SpringBootApplication
 *      -> 启动 Spring Boot
 *      -> 本质是创建并启动 Spring IoC 容器
 *      -> 扫描 com.itheima 下带 @RestController/@Service/@Mapper 等的类
 *      -> 自动配置数据源、MyBatis、Tomcat 等
 *
 * 4. 餐厅比喻：
 *    - Spring 容器     ：后厨配菜中心，准备好食材和厨师
 *    - Spring Framework：整套餐厅基础设施（灶台、水电）
 *    - Spring Boot     ：一键开店方案，水电灶台全配好，你只管写菜谱
 *
 *
 * 【三、Spring 容器就是 IoC 容器吗？】
 * 结论：日常开发中二者可以画等号；严格来说概念与实现之分。
 *
 * 1. 严格区分：
 *    - IoC 容器：通用概念/思想，泛指负责控制反转的容器（如 Guice 也有）
 *    - Spring 容器：Spring 对 IoC 概念的具体实现，全称 Spring IoC 容器
 *
 * 2. Spring 中的核心接口：
 *    - BeanFactory      ：最基础 IoC 容器，负责创建和管理 Bean
 *    - ApplicationContext：高级 IoC 容器，继承 BeanFactory，
 *                          额外提供事件发布、国际化、AOP 集成等；
 *                          Spring Boot 项目实际使用的就是它
 *
 * 3. 为什么平时混着叫？
 *    因为 IoC 容器是 Spring 最核心基石，项目里的 Controller、Service、Mapper
 *    的创建/注入/销毁都由 ApplicationContext 负责，所以日常直接称其为 Spring 容器。
 *
 *
 * 【四、三句话记忆】
 * 1. IoC 容器就是装 Bean 的池子，帮你 new 对象并注入依赖。
 * 2. Spring 容器是 Spring 框架的核心（ApplicationContext）。
 * 3. Spring Boot 不是替代 Spring，而是自动搭好 Spring 容器并简化配置。
 * ============================================================================
 */
