package com.itheima.controller;

import com.itheima.dto.UserDTO;
import com.itheima.entity.PageResult;
import com.itheima.entity.Result;
import com.itheima.entity.User;
import com.itheima.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class UserController {
    // 构造器注入Service对象
    private final UserService userService;
 // @Autowired 因为只有一个构造器,所以Autowired可以省略
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 根据条件分页查询
    @GetMapping("/users")
    public Result findByDTO(UserDTO userVO){
        log.info("userDTO:{}",userVO);
        // 调用Service查询
        // TODO 返回的数据有bug,稍后再修改
        PageResult<User> pageResult=userService.findByDTO(userVO);


        return Result.success(pageResult);
    }
}
