package com.itheima.mapper;

import com.itheima.entity.Dept;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface DeptMapper {

    @Insert("insert into t_dept (name,status,create_time,update_time)values (#{name}, #{status}, #{createTime}, #{updateTime})")
    void insertDept(Dept dept);

    @Update("update t_dept set name=#{name},status=#{status},update_time=#{updateTime} WHERE id=#{id}")
    void updateDept(Dept dept);
}
