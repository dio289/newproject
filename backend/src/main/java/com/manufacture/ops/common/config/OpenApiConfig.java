package com.manufacture.ops.common.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("中小制造企业智能设备运维与备件工单管理平台 API")
                        .version("1.0.0")
                        .description("本科毕业设计演示项目接口文档")
                        .contact(new Contact().name("Codex Full Stack")))
                .externalDocs(new ExternalDocumentation().description("Knife4j").url("/doc.html"));
    }
}
