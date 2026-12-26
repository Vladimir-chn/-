package com.itheima.controller;
import com.itheima.entity.Dept;
import com.itheima.entity.PageResult;
import com.itheima.entity.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class DeptController {
// Controller 中的 deptService，实际注入的是什么？
// 不是 DeptService 接口本身 而是 DeptServiceImpl 实现类对象
//接口不能直接实例化，Spring 将实现类 DeptServiceImpl 的 Bean 注入进来。
    @Autowired
    private DeptService deptService;

    // 这里不适合使用RequestMapping,它是一个通用的http请求方式
    // 如果要用等价于 @RequestMapping(value = "/depts", method = RequestMethod.POST)
    @PostMapping("/depts")
    public Result addDept(@RequestBody Dept dept){
        // @RequestBody将请求体中的JS0N数据转换为Java对象
//        System.out.println("接收到了前端的请求,添加部门");
        log.info("接收到了前端的请求,添加部门");
        System.out.println(dept);
        deptService.addDept(dept);
        return Result.success();
    }


    @PutMapping("/depts")
    public Result putDept(@RequestBody Dept dept){
//        System.out.println("接收到了前端的请求,修改部门"+dept);
        log.info("接收到了前端的请求,修改部门: {}",dept);
        deptService.updateDept(dept);
        return Result.success();
    }

    // @PathVariable 代表从路径中获取请求数据(必须的)
    @DeleteMapping("/depts/{id}")
    public Result deleteDept(@PathVariable Integer id){
//        System.out.println("接收到了前端的请求,删除部门"+id);
        log.info("接收到了前端的请求,删除部门: {}",id);
        // 调用service
        deptService.deleteDept(id);
        return Result.success();
    }


    @GetMapping("/depts/{id}")
    public Result findById(@PathVariable Integer id){
//        System.out.println("接收到了前端的请求,查询部门"+id);
        log.info("接收到了前端的请求,查询部门: {}",id);
        Dept dept=deptService.findById(id);
        return Result.success(dept);
    }

    //查询所有可用的部门(用户管理用的)
    @GetMapping("/depts/list")
    public Result findall(){
//        System.out.println("接收到了前端的请求,查询所有可用的部门");
        log.info("接收到了前端的请求,查询所有可用的部门");
        List<Dept> depts=deptService.list();
        return Result.success(depts);
    }

    // 分页查询
    @GetMapping("/depts")
    public Result findByDTO(String name,Integer status,Integer page,Integer pageSize){
//        System.out.println("接收到了前端的请求,分页查询");
        log.info("接收到了前端的请求,分页查询");
        System.out.println("name = "+name);
        System.out.println("status = "+status);
        System.out.println("page = "+page);
        System.out.println("pageSize = "+pageSize);
        // 调用Service
        // 返回?
        PageResult<Dept> pageResult=deptService.findByDTO(name,status,page,pageSize);
        return Result.success(pageResult);
    }
}
