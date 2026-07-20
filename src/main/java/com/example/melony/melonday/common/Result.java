package com.example.melony.melonday.common;

import lombok.Data;

@Data
public class Result<T> {
    private int code;
    private String message;
    private T data;
    private Long timestamp;


    public Result(){
        this.timestamp = System.currentTimeMillis();
    }
    public static<T> Result<T> success(T data){
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("Success");
        result.setData(data);
        return result;
    }

    public static<T> Result<T> success(String msg,T data){
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage(msg);
        result.setData(data);
        return result;
    }
    public static<T> Result<T> error(Integer code,String msg){
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(msg);
        return result;
    }
    public static<T> Result<T> error(String msg){

        return error(500, msg);
    }
}
