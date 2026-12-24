package com.easycoding.exception;

/**
 * Built-in common system error codes.
 */
public enum SystemErrorCode implements ErrorCode {
    INTERNAL_ERROR("SYS_500", "系统内部错误，请稍后重试", 500),
    REMOTE_CALL_ERROR("SYS_502", "下游服务调用异常", 502),
    SERVICE_UNAVAILABLE("SYS_503", "服务暂不可用，请稍后重试", 503),
    TIMEOUT("SYS_504", "系统处理超时", 504);

    private final String code;
    private final String message;
    private final int httpStatus;

    SystemErrorCode(String code, String message, int httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public int getHttpStatus() {
        return httpStatus;
    }
}
