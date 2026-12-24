package com.acme.exception;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 全局异常处理器的开关与配置项。
 */
@ConfigurationProperties(prefix = "easycoding.exception")
public class ExceptionProperties {

    /**
     * 是否启用全局异常处理器，默认开启。
     */
    private boolean enabled = true;

    /**
     * 是否在错误响应中返回异常详情（生产环境建议关闭）。
     */
    private boolean includeDetail = false;

    /**
     * 是否在错误响应中返回完整堆栈（仅建议开发/测试环境开启）。
     */
    private boolean includeStacktrace = false;

    /**
     * 是否记录业务异常日志（WARN 级别），默认开启。
     */
    private boolean logBizException = true;

    /**
     * 未捕获系统异常的默认错误码。
     */
    private String defaultErrorCode = "INTERNAL_ERROR";

    /**
     * 未捕获系统异常的默认提示文案。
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
