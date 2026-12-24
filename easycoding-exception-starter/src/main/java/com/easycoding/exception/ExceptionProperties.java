package com.easycoding.exception;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "easycoding.exception")
public class ExceptionProperties {
    /** Whether to enable global exception handling (default: true). */
    private boolean enabled = true;
    /** Whether to expose raw error messages for system or unknown exceptions (recommended: false in production). */
    private boolean exposeInternalMessage = false;
    /** Fallback default message when masking system exceptions (used if no i18n bundle matches). */
    private String defaultSystemMessage = "系统繁忙，请稍后重试";
    /** Default locale when the request does not specify a language (e.g., zh-CN, en, ja). */
    private String defaultLocale = "zh-CN";
    /** Additional i18n message bundle basenames (take precedence over the starter's built-in bundles). */
    private List<String> messageBasenames = new ArrayList<>();

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public boolean isExposeInternalMessage() { return exposeInternalMessage; }
    public void setExposeInternalMessage(boolean exposeInternalMessage) {
        this.exposeInternalMessage = exposeInternalMessage;
    }

    public String getDefaultSystemMessage() { return defaultSystemMessage; }
    public void setDefaultSystemMessage(String defaultSystemMessage) {
        this.defaultSystemMessage = defaultSystemMessage;
    }

    public String getDefaultLocale() { return defaultLocale; }
    public void setDefaultLocale(String defaultLocale) {
        this.defaultLocale = defaultLocale;
    }

    public List<String> getMessageBasenames() { return messageBasenames; }
    public void setMessageBasenames(List<String> messageBasenames) {
        this.messageBasenames = messageBasenames;
    }
}