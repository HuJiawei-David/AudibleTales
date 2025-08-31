package org.example.springboot_1.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.example.springboot_1.exception.ServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class TokenUtils {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}") // 以秒为单位
    private long expiration;

    /**
     * 创建 JWT Token
     */
    public String createToken(String userId, String role) {
        try {
            Date now = new Date();
            Date expiryDate = new Date(now.getTime() + expiration * 1000); // 设置过期时间

            return JWT.create()
                    .withSubject(userId) // 设置主题为用户ID
                    .withClaim("role", role) // 添加自定义声明，如用户角色
                    .withIssuedAt(now) // 签发时间
                    .withExpiresAt(expiryDate) // 过期时间
                    .sign(Algorithm.HMAC256(secret)); // 使用 HMAC256 算法和 secret 签名
        } catch (Exception e) {
            throw new ServiceException("500", "生成Token失败");
        }
    }

    /**
     * 验证 JWT Token
     */
    public DecodedJWT verifyToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(secret))
                    .build();
            return verifier.verify(token);
        } catch (Exception e) {
            throw new ServiceException("401", "无效的Token");
        }
    }

    /**
     * 从 Token 中获取用户ID
     */
    public String getUserIdFromToken(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getSubject();
    }

    /**
     * 从 Token 中获取用户角色
     */
    public String getUserRoleFromToken(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getClaim("role").asString();
    }
}

