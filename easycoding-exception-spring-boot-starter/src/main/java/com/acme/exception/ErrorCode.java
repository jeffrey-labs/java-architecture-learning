package com.acme.exception;

/**
 * 统一错误码接口，供各业务模块通过枚举等方式实现扩展。
 */
public interface ErrorCode {

    /**
     * 业务错误码（例如：USER_NOT_FOUND、ORDER_001）。
     */
    String getCode();

    /**
     * 面向调用方的默认错误提示信息。
     */
    String getMessage();

    /**
     * 对应的 HTTP 状态码，默认 400 Bad Request。
     */
    default int getHttpStatus() {
        return 400;
    }
}
