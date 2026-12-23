package com.paperreader.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS 跨域配置：让前端开发服务器（http://localhost:5173）能跨域调用后端（http://localhost:8080）。
 * 注意：allowedOriginPatterns("*") + allowCredentials(true) 只适合开发/教学环境；
 * 生产环境应把 allowedOriginPatterns 收窄为具体域名。
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
