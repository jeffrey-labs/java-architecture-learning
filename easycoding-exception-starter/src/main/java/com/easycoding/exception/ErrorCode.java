package com.easycoding.exception;

public interface ErrorCode {
    String getCode();
    String getMessage();
    /**
     * 对应的 HTTP 状态码，默认 400 Bad Request。
     */
    default int getHttpStatus() {
        return 400;
    }
}