package com.easycoding.exception;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.DispatcherServlet;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass(DispatcherServlet.class)
@EnableConfigurationProperties(ExceptionProperties.class)
@ConditionalOnProperty(prefix = "easycoding.exception", name = "enabled", havingValue = "true", matchIfMissing = true)
public class ExceptionAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(ErrorMessageResolver.class)
    public ErrorMessageResolver easycodingErrorMessageResolver(
            ObjectProvider<MessageSource> messageSourceProvider,
            ExceptionProperties properties) {
        return new ErrorMessageResolver(messageSourceProvider.getIfAvailable(), properties);
    }

    @Bean
    @ConditionalOnMissingBean(GlobalExceptionHandler.class)
    public GlobalExceptionHandler easycodingGlobalExceptionHandler(
            ExceptionProperties properties,
            ErrorMessageResolver messageResolver) {
        return new GlobalExceptionHandler(properties, messageResolver);
    }
}