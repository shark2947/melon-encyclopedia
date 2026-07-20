package com.example.melony.melonday.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 跨域配置类
 * 解决前端开发服务器（Vite）与后端 API 交互时的跨域问题
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * 配置全局跨域规则
     * 允许指定的前端源、请求方法、请求头，并支持携带凭证
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                                 // 允许所有路径
                .allowedOrigins("http://localhost:5173",          // Vite 默认端口
                        "http://localhost:5174")                  // Vite 备用端口
                .allowedMethods("GET", "POST", "PUT",             // 允许的请求方法
                        "DELETE", "OPTIONS")
                .allowedHeaders("*")                              // 允许所有请求头
                .allowCredentials(true)                           // 允许携带 Cookie
                .maxAge(3600);                                    // 预检请求缓存时间（秒）
    }
}