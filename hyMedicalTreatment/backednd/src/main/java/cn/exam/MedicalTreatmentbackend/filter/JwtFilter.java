package cn.exam.MedicalTreatmentbackend.filter;
import cn.exam.MedicalTreatmentbackend.model.AccountModel;
import cn.exam.MedicalTreatmentbackend.service.impl.UserDetailsServiceImpl;
import cn.exam.MedicalTreatmentbackend.util.JwtUtils;
import io.jsonwebtoken.ExpiredJwtException;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * JWT认证过滤器
 * 继承OncePerRequestFilter，确保每个请求只经过一次过滤
 * 主要功能：
 * 1. 从请求头中提取JWT令牌
 * 2. 验证令牌有效性并解析用户信息
 * 3. 将用户身份信息和权限设置到Spring Security上下文中
 * 4. 实现基于JWT的无状态认证机制
 */
@Component
public class JwtFilter extends OncePerRequestFilter {
    private static Logger logger = Logger.getLogger(JwtFilter.class);
    
    // 自定义用户详情服务，用于加载用户信息
    @Autowired
    private UserDetailsServiceImpl userDetailService;

    /**
     * 执行过滤器的核心方法
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param filterChain 过滤器链，用于调用后续过滤器
     * @throws ServletException Servlet异常
     * @throws IOException IO异常
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 设置响应内容类型为JSON
        response.setContentType("text/json;charset=utf-8");
        
        try {
            // 从请求头中获取Authorization字段的值
            String token = request.getHeader("Authorization");
            
            // 检查令牌是否存在且不为空
            if (StringUtils.hasLength(token)) {
                // 处理JWT令牌
                processJwtToken(token, request);
            }
        } catch (Exception e) {
            // 记录过滤器处理过程中的异常，但不中断过滤器链
            logger.error("JWT过滤器处理异常: " + e.getMessage(), e);
        }
        
        // 继续执行过滤器链
        filterChain.doFilter(request, response);
    }
    
    /**
     * 处理JWT令牌，解析用户信息并设置认证上下文
     * @param token JWT令牌
     * @param request HTTP请求对象
     */
    private void processJwtToken(String token, HttpServletRequest request) {
        try {
            // 解析JWT令牌获取用户名称
            String username = (String) JwtUtils.getClaims(token).get("uname");
            logger.debug("JWT解析用户: " + username);
            
            if (username != null) {
                // 获取用户角色信息
                String role = (String) JwtUtils.getClaims(token).get("role");
                
                // 加载用户详情
                UserDetails userDetails = userDetailService.loadUserByUsername(username);
                if (userDetails != null) {
                    AccountModel accountModel = (AccountModel) userDetails;
                    
                    // 将角色字符串转换为Spring Security权限对象列表
                    List<GrantedAuthority> authorities = AuthorityUtils.commaSeparatedStringToAuthorityList(role);
                    
                    // 创建认证令牌
                    UsernamePasswordAuthenticationToken authToken = 
                            new UsernamePasswordAuthenticationToken(accountModel, null, authorities);
                    
                    // 设置认证详情
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                    // 将认证信息设置到Spring Security上下文中
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    
                    logger.debug("用户 " + username + " 认证成功，角色: " + role);
                }
            }
        } catch (ExpiredJwtException e) {
            // 处理令牌过期异常
            logger.info("JWT令牌已过期: " + e.getMessage());
        } catch (Exception e) {
            // 处理其他JWT处理异常
            logger.error("JWT令牌处理失败: " + e.getMessage(), e);
        }
    }
}
