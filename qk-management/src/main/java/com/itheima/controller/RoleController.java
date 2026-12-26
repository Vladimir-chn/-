package com.itheima.controller;

import com.itheima.entity.PageResult;
import com.itheima.entity.Result;
import com.itheima.entity.Role;
import com.itheima.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// ctrl shift j 同时修改所有的同名单词

@RestController
@Slf4j
public class RoleController {
    @Autowired
    private RoleService roleService;

    @GetMapping("/roles")
    public Result findByDTO( String name, String label, Integer page, Integer pageSize){
        log.info("findByDTO({},{},{},{})",name,label,page,pageSize);
        //TODO 调用service
        PageResult<Role> pageResult=roleService.findByDTO(name,label,page,pageSize);
        return Result.success(pageResult);

    }
    @DeleteMapping("/roles/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("deleteById({})",id);
        //TODO 调用service
        roleService.deleteById(id);
        return Result.success();
        }

    @PostMapping("/roles")
    public Result addRole(@RequestBody Role role){
        log.info("addRole({})", role);
        //TODO 调用service
        roleService.addRole(role);
        return Result.success();
    }

    @GetMapping("/roles/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("findById({})", id);
        //TODO 调用service
        Role role = roleService.findById(id);
        return Result.success(role);
    }

    @PutMapping("/roles")
    public Result update(@RequestBody Role role){
        log.info("update({})", role);
        //TODO 调用service
        roleService.updateById(role);
        return Result.success();
    }

    @GetMapping("/roles/list")
    public Result findAll(){
        log.info("findAll()");
        //TODO 调用service
        List<Role> list=roleService.findAll();
        return Result.success(list);
    }
}
