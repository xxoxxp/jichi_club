package com.jichi.gateway.entity;


import com.jichi.gateway.enums.ResultCode;
import lombok.Data;

@Data
public class Result<T> {

    private String message;

    private Integer code;

    private T data;

    private Boolean success;

    public static Result ok(){
        Result result = new Result();
        result.setCode(ResultCode.SUCESS.getCode());
        result.setSuccess(true);
        result.setMessage("成功");
        return  result;
    }

    public static <T> Result ok(T data){
        Result result = new Result();
        result.setCode(ResultCode.SUCESS.getCode());
        result.setMessage("成功");
        result.setData(data);
        result.setSuccess(true);
        return  result;
    }

    public static Result fail(){
        Result result = new Result();
        result.setCode(ResultCode.FAIL.getCode());
        result.setSuccess(false);
        result.setMessage("失败");
        return  result;
    }

    public static <T> Result fail(T data){
        Result result = new Result();
        result.setCode(ResultCode.FAIL.getCode());
        result.setMessage("失败");
        result.setData(data);
        result.setSuccess(false);
        return  result;
    }

    public static Result fail(Integer code,String message){
        Result result = new Result();
        result.setCode(code);
        result.setSuccess(false);
        result.setMessage(message);
        return  result;
    }




}
