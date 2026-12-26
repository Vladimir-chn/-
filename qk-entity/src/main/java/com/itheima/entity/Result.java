package com.itheima.entity;

/**
 * 给前端响应的数据类型
 */

public class Result {
    private Integer code;
    private  String msg;
    private Object data;


    private Result(){}


    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public static Result success(){
        Result result=new Result();
        result.setCode(1);
        result.setMsg("success");
        return result;
    }
    public static Result success(Object data){
        Result result=new Result();
        result.setCode(1);
        result.setMsg("success");
        result.setData(data);
        return result;
    }

// 返回异常结束
    public static Result error(String msg){
        Result result=new Result();
        result.setCode(0);
        result.setMsg(msg);
        return result;
    }

}
