package com.acme.exception;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Switches and configuration properties for the global exception handler.
 */
@ConfigurationProperties(prefix = "easycoding.exception")
public class ExceptionProperties {

    /**
     * Whether to enable the global exception handler (default: true).
     */
    private boolean enabled = true;

    /**
     * Whether to include exception details in error responses (recommended: false in production).
     */
    private boolean includeDetail = false;

    /**
     * Whether to include full stack traces in error responses (recommended for dev/test only).
     */
    private boolean includeStacktrace = false;

    /**
     * Whether to log business exceptions at WARN level (default: true).
     */
    private boolean logBizException = true;

    /**
     * Default error code for uncaught system exceptions.
     */
    private String defaultErrorCode = "INTERNAL_ERROR";

    /**
     * Default error message for uncaught system exceptions.
     */
    private String defaultErrorMessage = "系统繁忙，请稍后重试";

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isIncludeDetail() {
        return includeDetail;
    }

    public void setIncludeDetail(boolean includeDetail) {
        this.includeDetail = includeDetail;
    }

    public boolean isIncludeStacktrace() {
        return includeStacktrace;
    }

    public void setIncludeStacktrace(boolean includeStacktrace) {
        this.includeStacktrace = includeStacktrace;
    }

    public boolean isLogBizException() {
        return logBizException;
    }

    public void setLogBizException(boolean logBizException) {
        this.logBizException = logBizException;
    }

    public String getDefaultErrorCode() {
        return defaultErrorCode;
    }

    public void setDefaultErrorCode(String defaultErrorCode) {
        this.defaultErrorCode = defaultErrorCode;
    }

    public String getDefaultErrorMessage() {
        return defaultErrorMessage;
    }

    public void setDefaultErrorMessage(String defaultErrorMessage) {
        this.defaultErrorMessage = defaultErrorMessage;
    }
}
