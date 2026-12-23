package com.paperreader.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 文档配置（springdoc-openapi）。
 * 启动后访问：
 *   Swagger UI   -> http://localhost:8080/swagger-ui.html
 *   OpenAPI JSON -> http://localhost:8080/v3/api-docs
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI paperreaderOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("PaperReader API")
                .description("论文阅读助手接口文档（实验二：用户 CRUD + 文档上传/列表/删除/下载）")
                .version("1.0.0"));
    }
}
