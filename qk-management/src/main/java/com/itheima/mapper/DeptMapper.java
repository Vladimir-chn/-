package com.itheima.mapper;

import com.itheima.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

// 为什么 mapper文件要用接口
// 因为MyBatis 会通过动态代理，自动帮你实现 Mapper 接口中的方法，所以我们不需要自己写实现类。
// 我写的其实是 数据库操作的声明，也就是告诉 MyBatis：我要执行什么 SQL，以及执行后返回什么数据。

// Mapper 接口不是数据库自己执行操作。
// deptMapper.insertDept(dept);
// 实际是 MyBatis 生成的动态代理对象接收调用，然后解析 SQL、绑定参数，
// 通过 JDBC 与 MySQL 通信，最终由 MySQL 执行 SQL。

@Mapper
public interface DeptMapper {

    @Insert("insert into t_dept (name,status,create_time,update_time)values (#{name}, #{status}, #{createTime}, #{updateTime})")
    void insertDept(Dept dept);

    @Update("update t_dept set name=#{name},status=#{status},update_time=#{updateTime} WHERE id=#{id}")
    void updateDept(Dept dept);

    @Delete("delete from t_dept where id =#{id}")
    void deleteDept(Integer id);

    @Select("select * from t_dept where id=#{id}")
    Dept findById(Integer id);

    // 查询所有可用的部门
    @Select("select * from t_dept where status=1")
    List<Dept> findAll();

    // 统计符合条件的部门的个数
    @Select("select count(*) from t_dept where name like concat('%',#{name},'%') and status=#{status}")
    long selectCount(String name, Integer status);
    // 分页查询,获取第page页的pageSize个数据
    @Select("select * from t_dept where name like concat('%',#{name},'%') and status=#{status} limit #{offset},#{pageSize}")
    List<Dept> findByPage(String name, Integer status, Integer offset, Integer pageSize);

//    @Select("select * from t_dept where name like concat('%',#{name},'%') and status=#{status}")
    List<Dept> page(String name, Integer status);
}
