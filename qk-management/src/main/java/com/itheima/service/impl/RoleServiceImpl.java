package com.itheima.service.impl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.entity.PageResult;
import com.itheima.entity.Role;
import com.itheima.mapper.RoleMapper;
import com.itheima.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public PageResult<Role> findByDTO(String name, String label, Integer page, Integer pageSize) {
        //启动分页查询
        PageHelper.startPage(page, pageSize);
        //只需要调用Mapper的按条件查询即可
        List<Role> roleList = roleMapper.findByDTO(name, label);
        //强制类型转换 为 Page
        Page<Role> pageInfo = (Page<Role>) roleList;
        //封装数据到PageResult中
        PageResult<Role> pageResult = new PageResult<>();
        pageResult.setTotal(pageInfo.getTotal());
        pageResult.setRows(pageInfo.getResult());
        return pageResult;
    }


    @Override
    public void deleteById(Integer id) {
        roleMapper.deleteById(id);
    }

    @Override
    public Role findById(Integer id) {
        Role role = roleMapper.findById(id);
        return role;
    }

    @Override
    public void addRole(Role role) {
        // 添加两个时间
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.insert(role);
    }

    @Override
    public void updateById(Role role) {
        //添加修改时间
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.updateById(role);
    }

    @Override
    public List<Role> findAll() {
        List<Role> rolelist=roleMapper.findAll();
        return rolelist;
    }
}
