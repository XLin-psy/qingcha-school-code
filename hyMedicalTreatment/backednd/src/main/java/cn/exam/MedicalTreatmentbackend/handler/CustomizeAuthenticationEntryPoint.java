package cn.exam.MedicalTreatmentbackend.handler;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认证入口点处理器
 * 实现AuthenticationEntryPoint接口
 * 主要功能：当用户尝试访问受保护资源但未进行认证时，提供统一的JSON格式错误响应
 */
@Component
public class CustomizeAuthenticationEntryPoint implements AuthenticationEntryPoint {
    
    /**
     * 处理未认证请求
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param authException 认证异常
     * @throws IOException IO异常
     * @throws ServletException Servlet异常
     */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        // 设置响应内容类型为JSON
        response.setContentType("text/json;charset=utf-8");
        
        // 创建统一响应对象，设置错误代码和错误消息
        // 错误代码10006：表示未登录或登录失效
        Msg errorMsg = Msg.fail()
                .code(10006)
                .mess("未登录或登录已失效，请重新登录");
        
        // 将响应对象转换为JSON字符串并写入响应体
        String jsonResponse = new ObjectMapper().writeValueAsString(errorMsg);
        response.getWriter().write(jsonResponse);
    }
}
