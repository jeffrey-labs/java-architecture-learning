//package com.easy.javaarchitecturelearning;
//
//import org.springframework.boot.web.servlet.FilterRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//// 注册为 FilterRegistrationBean（可配置 URL pattern、顺序等）
//@Configuration
//public class WebConfig {
//
//    @Bean
//    public FilterRegistrationBean<LoggingFilter> loggingFilter() {
//        FilterRegistrationBean<LoggingFilter> registration = new FilterRegistrationBean<>();
//        registration.setFilter(new LoggingFilter());
//        registration.addUrlPatterns("/api/*"); // 只拦截 /api 开头的请求
//        registration.setOrder(1); // 执行顺序（越小越先执行）
//        return registration;
//    }
//}