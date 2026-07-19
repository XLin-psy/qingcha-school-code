package cn.exam.MedicalTreatmentbackend.util;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 统一响应结果工具类
 * 用于封装API接口的响应数据，包含状态码、响应消息、成功标志和响应数据
 * 提供了链式调用方法，方便构建响应结果
 */
@Data
public class Msg {
    /**
     * 响应状态码
     * 20000表示成功，10000表示失败，可根据业务需求扩展其他状态码
     */
    private Integer code;
    
    /**
     * 响应消息
     * 描述操作结果的文本信息
     */
    private String message;
    
    /**
     * 响应是否成功的标志
     * true表示成功，false表示失败
     */
    private boolean success;
    
    /**
     * 响应数据
     * 存储需要返回给前端的数据，以键值对形式存储
     */
    private Map<String, Object> data = new HashMap<>();

    /**
     * 创建成功响应
     * 默认状态码20000，消息"响应成功"，成功标志为true
     * 
     * @return 成功响应对象
     */
    public static Msg success() {
        Msg msg = new Msg();
        msg.setCode(20000);
        msg.setMessage("响应成功");
        msg.setSuccess(true);
        return msg;
    }

    /**
     * 创建失败响应
     * 默认状态码10000，消息"响应失败"，成功标志为false
     * 
     * @return 失败响应对象
     */
    public static Msg fail() {
        Msg msg = new Msg();
        msg.setCode(10000);
        msg.setMessage("响应失败");
        msg.setSuccess(false);
        return msg;
    }

    /**
     * 添加响应数据
     * 以键值对形式将数据添加到响应对象中
     * 
     * @param key 数据键名
     * @param value 数据值
     * @return 当前响应对象，支持链式调用
     */
    public Msg data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    /**
     * 设置响应状态码
     * 
     * @param code 状态码
     * @return 当前响应对象，支持链式调用
     */
    public Msg code(Integer code) {
        this.setCode(code);
        return this;
    }

    /**
     * 设置响应消息
     * 
     * @param message 响应消息
     * @return 当前响应对象，支持链式调用
     */
    public Msg mess(String message) {
        this.setMessage(message);
        return this;
    }
}