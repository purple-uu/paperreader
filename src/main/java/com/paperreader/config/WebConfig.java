package com.paperreader.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 让 JSON 响应带上 charset=UTF-8。
 * 后端默认返回 Content-Type: application/json（不带 charset），
 * 部分客户端（如 PowerShell 5.1 的 Invoke-RestMethod）会按 Latin-1 解码中文导致乱码，
 * 设置 defaultCharset 后响应头变为 application/json;charset=UTF-8。
 *
 * 注意：Spring Boot 4 基于 Jackson 3，实际注册的是 JacksonJsonHttpMessageConverter；
 * 旧版本用 Jackson 2 的 MappingJackson2HttpMessageConverter，这里两者都兼容。
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        for (HttpMessageConverter<?> converter : converters) {
            if (converter instanceof JacksonJsonHttpMessageConverter jc) {
                jc.setDefaultCharset(StandardCharsets.UTF_8);
            } else if (converter instanceof MappingJackson2HttpMessageConverter j2c) {
                j2c.setDefaultCharset(StandardCharsets.UTF_8);
            }
        }
    }
}
