package com.acme.exception;

import java.util.Objects;

/**
 * Unified business exception.
 */
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String code;
    private final int httpStatus;
    private final ErrorCode errorCode;

    public BizException(ErrorCode errorCode) {
        this(errorCode, Objects.requireNonNull(errorCode, "errorCode must not be null").getMessage(), null);
    }

    public BizException(ErrorCode errorCode, String message) {
        this(errorCode, message, null);
    }

    public BizException(ErrorCode errorCode, Throwable cause) {
        this(errorCode, Objects.requireNonNull(errorCode, "errorCode must not be null").getMessage(), cause);
    }

    public BizException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        Objects.requireNonNull(errorCode, "errorCode must not be null");
        this.errorCode = errorCode;
        this.code = errorCode.getCode();
        this.httpStatus = errorCode.getHttpStatus();
    }

    public BizException(String code, String message) {
        this(code, message, 400, null);
    }

    public BizException(String code, String message, int httpStatus) {
        this(code, message, httpStatus, null);
    }

    public BizException(String code, String message, int httpStatus, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
        this.code = Objects.requireNonNull(code, "code must not be null");
        this.httpStatus = httpStatus;
    }

    public String getCode() {
        return code;
    }

    public int getHttpStatus() {
        return httpStatus;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
