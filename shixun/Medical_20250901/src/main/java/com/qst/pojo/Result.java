package com.qst.pojo;
//消息对象
public class Result {
    private Integer code;//状态码，100：失败；200：成功
    private String message;//消息
    private   Object data;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    private Result(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;

    }
    private Result(){};
    public static Result ok(){
        return new Result(200,"操作成功",null);
    }
    public static Result ok(String message,Object data){
        return new Result(200,"操作成功",data);
    }
    public static Result fail(String message){
        return new Result(100,message,null);
    }
    public static Result fail(Integer code,String message){
        return new Result(100,message,null);
    }
}

