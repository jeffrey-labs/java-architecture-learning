package com.easycoding.exception;

public interface ErrorCode {
    String getCode();
    String getMessage();

    /**
     * Internationalization message key, defaults to {@code error.<code/>}.
     */
    default String getMessageKey() {
        return "error." + getCode();
    }

    /**
     * Corresponding HTTP status code, defaults to 400 Bad Request.
     */
    default int getHttpStatus() {
        return 400;
    }
}