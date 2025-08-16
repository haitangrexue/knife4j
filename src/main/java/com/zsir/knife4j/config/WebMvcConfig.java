package com.zsir.knife4j.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author zjj
 * @date 2025年07月30日 9:27
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    //视图解析器注册
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        //若设置spring.web.resources.add-mappings=false，则需要做如下映射，否则swagger无法解析
        registry.addResourceHandler("doc.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
    }

}
