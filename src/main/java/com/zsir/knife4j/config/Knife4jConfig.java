package com.zsir.knife4j.config;

import com.github.xiaoymin.knife4j.spring.extension.OpenApiExtensionResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import springfox.documentation.builders.*;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.service.ParameterType;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zjj
 * @date 2025年07月30日 9:27
 */
@Configuration
@EnableSwagger2WebMvc
public class Knife4jConfig {
    @Resource
    private OpenApiExtensionResolver openApiExtensionResolver;

    @Bean
    public Docket createRestApi() {
        List globalRequestParameters = new ArrayList<>();
        globalRequestParameters.add(new RequestParameterBuilder()
                .in(ParameterType.HEADER)
                .name("x-token").description("认证令牌token")
                // 非必需，这里是全局配置，然而在登陆的时候是不用验证的
                .required(false).build());
        return new Docket(DocumentationType.OAS_30)
                .groupName("业务模块")
                .extensions(openApiExtensionResolver.buildSettingExtensions())
                .globalRequestParameters(globalRequestParameters)
                .useDefaultResponseMessages(true)
                .globalResponses(HttpMethod.GET, responseMessageList())
                .globalResponses(HttpMethod.POST, responseMessageList())
                .globalResponses(HttpMethod.PUT, responseMessageList())
                .globalResponses(HttpMethod.DELETE, responseMessageList())
                .apiInfo(apiInfo())
                .pathMapping("/")
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.zsir.knife4j"))
                .paths(PathSelectors.any())
                .build();
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("标题").description("简介").termsOfServiceUrl("服务URL")
                .license("GPL v3.0")
                .contact(new Contact("作者", "主页", "邮箱"))
                .version("版本").build();
    }

    private List responseMessageList() {
        List responseList = new ArrayList<>();
        responseList.add(new ResponseBuilder().code("100").description("状态码100").build());
        responseList.add(new ResponseBuilder().code("200").description("状态码200").build());
        return responseList;
    }

}