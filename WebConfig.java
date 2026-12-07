package com.futurepath.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AdminAuthInterceptor adminAuthInterceptor;
    private final StudentAuthInterceptor studentAuthInterceptor;

    public WebConfig(
            AdminAuthInterceptor adminAuthInterceptor,
            StudentAuthInterceptor studentAuthInterceptor) {

        this.adminAuthInterceptor = adminAuthInterceptor;
        this.studentAuthInterceptor = studentAuthInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // ADMIN ROUTE PROTECTION
        registry.addInterceptor(adminAuthInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns(
                        "/admin/login",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/favicon.ico"
                );

        // STUDENT ROUTE PROTECTION
        registry.addInterceptor(studentAuthInterceptor)
                .addPathPatterns("/student/**")
                .excludePathPatterns(
                        "/student/login",
                        "/student/register",
                        "/student/dashboard",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/favicon.ico"
                );
    }
}