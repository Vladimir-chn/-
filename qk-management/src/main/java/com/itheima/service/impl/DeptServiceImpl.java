package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.entity.Dept;
import com.itheima.entity.PageResult;
import com.itheima.mapper.DeptMapper;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

// 注解	        所属层	作用
// @Controller	控制层	接收前端请求
// @Service	    业务层	处理业务逻辑
// @Repository	持久层	数据访问层组件
// @Component	通用组件	注册普通组件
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

    @Override
    public void deleteDept(Integer id) {
        // 直接调用Mapper的删除
        deptMapper.deleteDept(id);
    }

    @Override
    public Dept findById(Integer id) {
        // 直接调用Mapper查询
        Dept dept=deptMapper.findById(id);
        return dept;

    }

    @Override
    public List<Dept> list() {
        // 直接调用Mapper
        List<Dept> depts=deptMapper.findAll();
        return depts;
    }

    @Override
    public PageResult<Dept> findByDTO(String name, Integer status, Integer page, Integer pageSize) {
//        // total = 统计总共有多少个符合条件的数据
//        long total=deptMapper.selectCount(name,status);
//        // rows = 分页查询,获取当前page页的数据
//        Integer offSet = (page - 1) * pageSize;
//        List<Dept> rows=deptMapper.findByPage(name,status,offSet,pageSize);
//        // 将上面两个数据封装成PageResult 对象
//        PageResult<Dept> pageResult=new PageResult<>();
//        pageResult.setTotal(total);
//        pageResult.setRows(rows);


        // 使用分页插件
        // 开启分页
        PageHelper.startPage(page, pageSize);
        // 正常查询，不要考虑分页的事情
        List<Dept> depts = deptMapper.page(name,status);
        // 对depts强制类型转换
        Page<Dept> pageInfo = (Page<Dept>) depts;
        // 获取总条数
        long total = pageInfo.getTotal();
        // 获取本页数据
        List<Dept> result = pageInfo.getResult();
        // 封装到PageResult
        PageResult<Dept> pageResult = new PageResult<>();
        pageResult.setTotal(total);
        pageResult.setRows(result);
        // 返回PageResult对象
        return pageResult;
    }
}
