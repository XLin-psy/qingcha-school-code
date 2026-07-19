package com.phjr.interceptor;
import java.io.PrintWriter;

import com.alibaba.fastjson.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.http.HttpStatus;

import com.phjr.annotation.IgnoreAuth;
import com.phjr.entity.TokenEntity;
import com.phjr.service.TokenService;
import com.phjr.utils.R;

/**
 * 权限(Token)验证
 */
@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    public static final String LOGIN_TOKEN_KEY = "Token";

    @Autowired
    private TokenService tokenService;

	@Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

		//支持跨域请求
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE"); // 允许的HTTP方法
        response.setHeader("Access-Control-Max-Age", "3600"); // 预检请求缓存时间（1小时），避免重复OPTIONS请求
        response.setHeader("Access-Control-Allow-Credentials", "true"); // 允许跨域携带Cookie/Session
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with,request-source,Token, Origin,imgType, Content-Type, cache-control,postman-token,Cookie, Accept,authorization");
        // 允许的请求头（必须包含Token）
        response.setHeader("Access-Control-Allow-Origin", request.getHeader("Origin")); // 允许的跨域源（与前端请求的Origin一致）
	// 跨域时会首先发送一个OPTIONS请求，这里我们给OPTIONS请求直接返回正常状态
	if (request.getMethod().equals(RequestMethod.OPTIONS.name())) {
        	response.setStatus(HttpStatus.OK.value());
            return false;
        }

        IgnoreAuth annotation;// 声明注解变量：存储@IgnoreAuth注解
        if (handler instanceof HandlerMethod) {// 判断处理器是否是Controller方法（HandlerMethod）
            // 是Controller方法：获取方法上的@IgnoreAuth注解
            annotation = ((HandlerMethod) handler).getMethodAnnotation(IgnoreAuth.class);
        } else {
            return true;// 不是Controller方法：直接放行
        }

        //从header中获取token
        String token = request.getHeader(LOGIN_TOKEN_KEY);

        /**
         * 不需要验证权限的方法直接放过
         */
        if(annotation!=null) {
        	return true;
        }

        TokenEntity tokenEntity = null; // 声明Token实体：存储Token关联的用户信息
        if(StringUtils.isNotBlank(token)) { // 判断Token是否非空（StringUtils.isNotBlank：非null、非空字符串、非全空格）
            // Token非空：调用业务层查询Token对应的TokenEntity（从数据库/缓存中查）
            tokenEntity = tokenService.getTokenEntity(token);
        }

        if(tokenEntity != null) { // Token有效（查询到了对应的用户信息）
            // 将用户信息存入Session：供后续Controller方法使用
            request.getSession().setAttribute("userId", tokenEntity.getUserid()); // 用户ID
            request.getSession().setAttribute("role", tokenEntity.getRole()); // 用户角色（如admin、qiye）
            request.getSession().setAttribute("tableName", tokenEntity.getTablename()); // 角色对应的表名（如qiye）
            request.getSession().setAttribute("username", tokenEntity.getUsername()); // 用户名/企业编号
            return true; // 放行：继续执行Controller方法
        }

        // Token无效/为空：返回401权限错误，终止请求
        PrintWriter writer = null; // 声明打印流：用于写入响应体
        response.setCharacterEncoding("UTF-8"); // 设置响应编码为UTF-8（避免中文乱码）
        response.setContentType("application/json; charset=utf-8"); // 设置响应类型为JSON
        try {
            writer = response.getWriter(); // 获取响应体的打印流
            // 将自定义响应类R转为JSON字符串，写入响应体
            writer.print(JSONObject.toJSONString(R.error(401, "请检查是否授予权限，请求将跳转登录页面！")));
        } finally {
            if(writer != null){ // 关闭打印流，释放资源
                writer.close();
            }
        }
//				throw new EIException("请检查是否授予权限，请求将跳转登录页面！", 401); // 注释的异常抛出逻辑
        return false; // 返回false：拦截请求，不再执行Controller方法
    }
}
