package com.itheima.mapper;

import com.itheima.dto.UserDTO;
import com.itheima.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;


@Mapper
public interface UserMapper {
    List<User> findByDTO(UserDTO userDTO);
}
