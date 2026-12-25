package com.itheima.controller;
import com.itheima.entity.Dept;
import com.itheima.entity.Result;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;

    @PostMapping("/depts")
    // 这里不嫩使用RequestMapping
    public Result addDept(@RequestBody Dept dept){
        // @RequestBody将请求体中的JS0N数据转换为Java对象
        System.out.println("接收到了前端的请求,添加部门");
        System.out.println(dept);

        return Result.success();
    }
}
