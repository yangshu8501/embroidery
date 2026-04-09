package com.heritage.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置静态资源访问
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:D:/upload/");
        // 👇 2. 新增：视频资源映射
        registry.addResourceHandler("/videos/**")
                .addResourceLocations("file:D:/upload/videos/");
    }
}