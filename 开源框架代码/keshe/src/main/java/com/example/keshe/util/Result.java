package com.example.keshe.util;

public class Result<T> {
    private int code;
    private String message;
    private T data;

    private Result() {}

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 200;
        result.message = "成功";
        result.data = data;
        return result;
    }


    public static Result<String> success(String message) {
        Result<String> result = new Result<>();
        result.code = 200;
        result.message = message;
        return result;
    }

    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.code = 500;
        result.message = message;
        result.data = null; // 错误时数据字段为null
        return result;
    }

    // Getter方法
    public int getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
}