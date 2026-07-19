package cn.exam.MedicalTreatmentbackend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * JWT工具类
 * 用于生成、验证和解析JWT(JSON Web Token)令牌
 * 支持用户身份验证和信息传递
 */
public class JwtUtils {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);
    
    /**
     * JWT令牌过期时间（6小时，单位：毫秒）
     */
    public static final long EXPIRE = 1000 * 60 * 60 * 6;
    
    /**
     * JWT签名密钥
     * 用于验证令牌的完整性和真实性
     */
    public static final String APP_SECRET = "ukc8BDbRigUDaY6pZFfWus2jZWLPHO";

    /**
     * 生成JWT令牌
     * 
     * @param id 用户ID
     * @param uname 用户名
     * @param role 用户角色
     * @return 生成的JWT令牌字符串
     */
    public static String getJwtToken(Long id, String uname, String role) {
        logger.info("生成JWT令牌，用户ID: {}", id);
        
        return Jwts.builder()
                // 设置令牌头部信息
                .setHeaderParam("typ", "JWT")
                .setHeaderParam("alg", "HS256")
                // 设置令牌主题
                .setSubject("medical-user")
                // 设置令牌签发时间
                .setIssuedAt(new Date())
                // 设置令牌过期时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE))
                // 设置令牌中的自定义数据
                .claim("id", id)
                .claim("uname", uname)
                .claim("role", role)
                // 使用HMAC-SHA256算法和密钥签名
                .signWith(SignatureAlgorithm.HS256, APP_SECRET)
                // 压缩生成最终令牌
                .compact();
    }

    /**
     * 验证JWT令牌是否有效
     * 
     * @param jwtToken JWT令牌字符串
     * @return 如果令牌有效返回true，否则返回false
     */
    public static boolean checkToken(String jwtToken) {
        if (!StringUtils.hasLength(jwtToken)) {
            logger.warn("JWT令牌为空");
            return false;
        }
        
        try {
            Jwts.parser().setSigningKey(APP_SECRET).parseClaimsJws(jwtToken);
            logger.debug("JWT令牌验证成功");
            return true;
        } catch (Exception e) {
            logger.warn("JWT令牌验证失败: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 从HTTP请求头中获取并验证JWT令牌
     * 
     * @param request HTTP请求对象
     * @return 如果令牌有效返回true，否则返回false
     */
    public static boolean checkToken(HttpServletRequest request) {
        try {
            String jwtToken = request.getHeader("token");
            return checkToken(jwtToken);
        } catch (Exception e) {
            logger.warn("从请求头获取JWT令牌失败: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 解析JWT令牌，获取Claims对象
     * 
     * @param jwtToken JWT令牌字符串
     * @return 令牌中的Claims对象，如果令牌无效返回null
     */
    public static Claims getClaims(String jwtToken) {
        if (!StringUtils.hasLength(jwtToken)) {
            logger.warn("JWT令牌为空，无法解析Claims");
            return null;
        }
        
        try {
            Jws<Claims> claimsJws = Jwts.parser().setSigningKey(APP_SECRET).parseClaimsJws(jwtToken);
            return claimsJws.getBody();
        } catch (Exception e) {
            logger.warn("解析JWT令牌Claims失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 从HTTP请求头中获取JWT令牌并提取用户ID
     * 
     * @param request HTTP请求对象
     * @return 用户ID字符串，如果无法获取返回空字符串
     */
    public static String getMemberIdByJwtToken(HttpServletRequest request) {
        try {
            String jwtToken = request.getHeader("token");
            if (!StringUtils.hasLength(jwtToken)) {
                logger.warn("请求头中未包含JWT令牌");
                return "";
            }
            
            Claims claims = getClaims(jwtToken);
            if (claims != null) {
                return String.valueOf(claims.get("id"));
            }
        } catch (Exception e) {
            logger.warn("从JWT令牌获取用户ID失败: {}", e.getMessage());
        }
        return "";
    }
}
