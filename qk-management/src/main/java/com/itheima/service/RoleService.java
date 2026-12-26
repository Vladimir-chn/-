package com.itheima.service;

import com.itheima.entity.PageResult;
import com.itheima.entity.Role;

import java.util.List;

public interface RoleService {
    PageResult<Role> findByDTO(String name, String label, Integer page, Integer pageSize);

    void deleteById(Integer id);

    void addRole(Role role);

    Role findById(Integer id);

    void updateById(Role role);

    List<Role> findAll();
}
