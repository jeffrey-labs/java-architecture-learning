package com.easycoding.exception;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "easycoding.exception")
public class ExceptionProperties {
    /** 是否启用全局异常处理，默认开启 */
    private boolean enabled = true;
    /** 未知异常时是否把原始错误信息返回（生产建议 false） */
    private boolean exposeInternalMessage = false;
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public boolean isExposeInternalMessage() { return exposeInternalMessage; }
    public void setExposeInternalMessage(boolean exposeInternalMessage) {
        this.exposeInternalMessage = exposeInternalMessage;
    }
}