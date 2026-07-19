package cn.exam.MedicalTreatmentbackend.handler;
import cn.exam.MedicalTreatmentbackend.model.AccountInfoModel;
import cn.exam.MedicalTreatmentbackend.model.AccountModel;
import cn.exam.MedicalTreatmentbackend.util.JwtUtils;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认证成功处理器
 * 实现AuthenticationSuccessHandler接口
 * 主要功能：当用户登录认证成功时，生成JWT令牌并返回用户基本信息
 */
@Component
public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    
    // 角色前缀常量
    private static final String ROLE_PREFIX = "ROLE_";

    /**
     * 处理认证成功情况
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param authentication 认证对象，包含用户认证信息
     * @throws IOException IO异常
     * @throws ServletException Servlet异常
     */
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        // 设置响应内容类型为JSON
        response.setContentType("text/json;charset=utf-8");
        
        // 从认证对象中获取用户模型
        AccountModel userModel = (AccountModel) authentication.getPrincipal();
        
        // 生成JWT令牌
        String jwtToken = JwtUtils.getJwtToken(userModel.getId(), userModel.getUname(), userModel.getUtype());
        
        // 将认证信息设置到Spring Security上下文中
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        // 构建用户信息模型，用于返回给前端
        AccountInfoModel userInfo = buildUserInfoModel(userModel);
        
        // 创建统一响应对象，设置成功消息和数据
        Msg successMsg = Msg.success()
                .mess("登录成功")
                .data("token", jwtToken)
                .data("userInfo", userInfo);
        
        // 将响应对象转换为JSON字符串并写入响应体
        String jsonResponse = new ObjectMapper().writeValueAsString(successMsg);
        response.getWriter().write(jsonResponse);
    }
    
    /**
     * 构建用户信息模型
     * @param userModel 用户模型
     * @return 简化的用户信息模型，适合返回给前端
     */
    private AccountInfoModel buildUserInfoModel(AccountModel userModel) {
        AccountInfoModel infoModel = new AccountInfoModel();
        
        // 设置用户真实姓名
        infoModel.setRealname(userModel.getUrealName());
        
        // 设置用户类型（去除ROLE_前缀）
        String userType = userModel.getUtype();
        if (userType != null && userType.startsWith(ROLE_PREFIX)) {
            userType = userType.substring(ROLE_PREFIX.length());
        }
        infoModel.setUtype(userType);
        
        return infoModel;
    }
}
