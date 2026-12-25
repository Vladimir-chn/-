package com.itheima.service;

import com.itheima.entity.Dept;

public interface DeptService {
    void addDept(Dept dept);
    void updateDept(Dept dept);
    void deleteDept(Integer id);
    Dept findById(Integer id);
}


