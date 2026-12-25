package com.itheima.service.impl;

import com.itheima.entity.Dept;
import com.itheima.mapper.DeptMapper;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;


@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;


    @Override
    public void addDept(Dept dept) {
        // 补全字段
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        // 提交给mapper处理
        deptMapper.insertDept(dept);
    }
    @Override
    public void updateDept(Dept dept){
        // 第一步：补充更新时间
        dept.setUpdateTime(LocalDateTime.now());
        // 第二步：调用 Mapper，真正修改数据库
        deptMapper.updateDept(dept);
    }
}
