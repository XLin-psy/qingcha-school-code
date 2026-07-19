package cn.exam.MedicalTreatmentbackend.handler;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.log4j.Logger;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认证失败处理器
 * 实现AuthenticationFailureHandler接口
 * 主要功能：当用户登录认证失败时，提供统一的JSON格式错误响应
 */
@Component
public class MyAuthenticationFailHandler implements AuthenticationFailureHandler {
    private static final Logger logger = Logger.getLogger(MyAuthenticationFailHandler.class);

    /**
     * 处理认证失败情况
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param exception 认证异常，包含失败原因
     * @throws IOException IO异常
     * @throws ServletException Servlet异常
     */
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        // 记录认证失败日志
        logger.info("用户认证失败: " + exception.getMessage());
        
        // 设置响应内容类型为JSON
        response.setContentType("text/json;charset=utf-8");
        
        // 创建统一响应对象，设置错误消息
        Msg errorMsg = Msg.fail().mess("用户名或密码错误，请重新输入");
        
        // 将响应对象转换为JSON字符串并写入响应体
        String jsonResponse = new ObjectMapper().writeValueAsString(errorMsg);
        response.getWriter().write(jsonResponse);
    }
}
