package com.easycoding.exception;

/**
 * System exception representing unexpected internal errors, infrastructure faults, or downstream service failures.
 */
public class SystemException extends BaseException {
    private static final int DEFAULT_HTTP_STATUS = 500;

    public SystemException(ErrorCode errorCode) {
        super(errorCode);
    }

    public SystemException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public SystemException(ErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }

    public SystemException(ErrorCode errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }

    public SystemException(ErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }

    public SystemException(ErrorCode errorCode, Object[] args, Throwable cause) {
        super(errorCode, args, cause);
    }

    public static SystemException of(ErrorCode errorCode, Object... args) {
        return new SystemException(errorCode, args);
    }

    public SystemException(String code, String message) {
        super(code, message, DEFAULT_HTTP_STATUS);
    }

    public SystemException(String code, String message, int httpStatus) {
        super(code, message, httpStatus);
    }

    public SystemException(String code, String message, Throwable cause) {
        super(code, message, DEFAULT_HTTP_STATUS, cause);
    }

    public SystemException(String message, Throwable cause) {
        super(SystemErrorCode.INTERNAL_ERROR.getCode(), message, DEFAULT_HTTP_STATUS, cause);
    }

    @Override
    public ErrorType getErrorType() {
        return ErrorType.SYSTEM;
    }
}
