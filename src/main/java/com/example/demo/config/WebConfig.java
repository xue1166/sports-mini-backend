package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Value("${upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")            // ① 匹配网址 /uploads/xxx
                .addResourceLocations(Paths.get(uploadDir).toUri().toString());  // ② 去这个文件夹找
    }
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())   // 门卫上岗
                .addPathPatterns("/**")                   // 守所有请求
                .excludePathPatterns(                     // 但这些地方放行,不用登录
                        "/",                                  // 首页入口(会跳到 index.html)
                        "/favicon.ico",
                        "/user/login",                        // 登录
                        "/user/register",                     // 注册
                        "/uploads/**",                        // 已上传的视频/图片
                        "/*.html",                            // 所有前端页面
                        "/*.css",
                        "/*.js",
                        "/video/list",
                        "/error"                              // Spring 错误页
                );
    }
}
