package com.itheima.mapper;
import com.github.pagehelper.Page;
import com.itheima.entity.Role;
import org.apache.ibatis.annotations.*;


import java.util.List;

@Mapper
public interface RoleMapper {

    @Select("SELECT * FROM role")
    List<Role> findAll();

    @Update("UPDATE role SET name = #{name}, label = #{label},remark=#{remark},update_time=#{updateTime} WHERE id = #{id}")
    void updateById(Role role);

    @Select("select id, name, label, remark, create_time, update_time from role where id = #{id}")
    Role findById(Integer id);

    @Insert("insert into role(name, label, remark, create_time, update_time) values (#{name}, #{label}, #{remark}, #{createTime}, #{updateTime})")
    void insert(Role role);

    @Delete("DELETE FROM role WHERE id = #{id}")
    void deleteById(Integer id);

    List<Role> findByDTO(String name, String label);
}
