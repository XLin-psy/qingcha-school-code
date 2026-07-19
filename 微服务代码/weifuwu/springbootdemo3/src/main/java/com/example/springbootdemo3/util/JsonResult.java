package com.example.springbootdemo3.util;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class JsonResult {
    /*状态码*/
    private Integer code;
    /*响应消息*/
    private String msg;
    /*响应是否成功标志*/
    private boolean success;
    /*响应的数据(添加多个数据)*/
    private Map<String, Object> data = new HashMap<>();

    /**
     * 响应成功函数
     *
     * @return
     */
    public static JsonResult success() {
        JsonResult jsonResult = new JsonResult();
//        jsonResult.setCode(20000);
        jsonResult.setCode(0);
        jsonResult.setMsg("响应成功");
        jsonResult.setSuccess(true);
        return jsonResult;
    }

    /**
     * 响应失败函数
     *
     * @return
     */
    public static JsonResult fail() {
        JsonResult jsonResult = new JsonResult();
//        jsonResult.setCode(10000);
        jsonResult.setCode(1);
        jsonResult.setMsg("响应失败");
        jsonResult.setSuccess(false);
        return jsonResult;
    }

    /**
     * 添加响应数据
     *
     * @return
     */
    public JsonResult data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    /**
     * 修改状态码
     *
     * @return
     */
    public JsonResult code(Integer code) {
        this.setCode(code);
        return this;
    }

    /**
     * 修改消息
     *
     * @return
     */
    public JsonResult mess(String str) {
        this.setMsg(str);
        return this;
    }
}