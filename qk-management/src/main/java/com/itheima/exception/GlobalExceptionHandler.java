package com.itheima.exception;

import com.itheima.controller.DeptController;
import com.itheima.entity.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 自定义全局异常处理器,输出Controller层的异常
@Slf4j
@RestControllerAdvice
// 等价于RestController+ResponseBody
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateKeyException.class)
    public Result exceptionHandler(DuplicateKeyException e){
        String message = e.getMessage();
        log.error("错误信息{}", message);
        //给前端返回数据
        return Result.error("该数据已经存在,请勿重复提交");
    }

    //添加一个捕获异常的方法
    // 返回的对象,是返回给前端
    // 添加注解,声明要捕获那种类型的异常
    @ExceptionHandler(Exception.class)
    public Result exceptionHandler(Exception e){
        String message = e.getMessage();
        log.info("错误信息 {}",message);
        return Result.error(message);
    }
}
