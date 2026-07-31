package com.example.melony.melonday.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.nio.file.Paths;

/**
 * 跨域配置类 + 静态资源映射
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /** 上传目录绝对路径，与 FileUploadController 保持一致 */
    private final String uploadPath;

    public CorsConfig(@Value("${file.upload-path:uploads}") String uploadPath) {
        // 与 FileUploadController 使用相同的路径解析逻辑
        File pathFile = new File(uploadPath);
        if (pathFile.isAbsolute()) {
            this.uploadPath = pathFile.getPath().replace('\\', '/');
        } else {
            this.uploadPath = Paths.get(System.getProperty("user.dir"), uploadPath)
                    .toString().replace('\\', '/');
        }
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT",
                        "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String location = "file:" + uploadPath;
        if (!location.endsWith("/")) {
            location += "/";
        }
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location);
    }
}