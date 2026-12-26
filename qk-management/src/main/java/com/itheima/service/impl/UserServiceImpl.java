package com.itheima.service.impl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.dto.UserDTO;
import com.itheima.entity.PageResult;
import com.itheima.entity.User;
import com.itheima.mapper.UserMapper;
import com.itheima.service.UserService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    // 构造器注入
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    // 分页查询用户列表
    @Override
    public PageResult<User> findByDTO(UserDTO userDTO) {
        // 开启分页
        PageHelper.startPage(userDTO.getPage(),userDTO.getPageSize());
        // 调用Mapper的条件查询
        List<User> userList = userMapper.findByDTO(userDTO);
        //强制转换为Page对象
        Page<User> pageInfo = (Page<User>) userList;
        //创建PageResult对象
        PageResult<User> pageResult = new PageResult<>();
        //将数据设置为pageResult
        pageResult.setTotal(pageInfo.getTotal());
        pageResult.setRows(pageInfo.getResult());

        return pageResult;

    }
}
