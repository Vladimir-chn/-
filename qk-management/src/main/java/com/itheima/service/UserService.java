package com.itheima.service;

import com.itheima.dto.UserDTO;
import com.itheima.entity.PageResult;
import com.itheima.entity.User;

public interface UserService {
    PageResult<User> findByDTO(UserDTO userDTO);

}
