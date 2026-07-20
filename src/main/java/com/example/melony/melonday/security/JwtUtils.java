package com.example.melony.melonday.security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT 令牌工具类，提供令牌的生成、解析、验证及信息提取功能
 */
@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire}")
    private Long expire;

    /**
     * 获取 HMAC-SHA 密钥对象
     *
     * @return 用于签名和验证的 SecretKey 实例
     */
    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成 JWT 令牌
     *
     * @param userId   用户 ID
     * @param username 用户名
     * @param role     用户角色
     * @return 生成的 JWT 令牌字符串
     */
    public String generateToken(Integer userId, String username, String role) {
        return Jwts.builder()
                .claim("userId", userId)
                .claim("username", username)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expire))
                .signWith(getKey())
                .compact();
    }

    /**
     * 解析 JWT 令牌，获取其载荷信息
     *
     * @param token JWT 令牌字符串
     * @return 解析后的 Claims 对象，包含所有声明信息
     */
    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * 从 JWT 令牌中提取用户 ID
     *
     * @param token JWT 令牌字符串
     * @return 用户 ID
     */
    public Integer getUserId(String token) {
        return parseToken(token).get("userId", Integer.class);
    }

    /**
     * 从 JWT 令牌中提取用户名
     *
     * @param token JWT 令牌字符串
     * @return 用户名
     */
    public String getUsername(String token) {
        return parseToken(token).get("username", String.class);
    }

    /**
     * 从 JWT 令牌中提取用户角色
     *
     * @param token JWT 令牌字符串
     * @return 用户角色
     */
    public String getRole(String token) {
        return parseToken(token).get("role", String.class);
    }

    /**
     * 验证 JWT 令牌是否合法有效
     *
     * @param token JWT 令牌字符串
     * @return 令牌有效返回 true，否则返回 false
     */
    public boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}