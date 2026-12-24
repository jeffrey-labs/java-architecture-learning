package com.easycoding.exception;

/**
 * Business exception representing expected business rule violations, missing resources, or state conflicts.
 */
public class BusinessException extends BaseException {
    private static final int DEFAULT_HTTP_STATUS = 400;

    public BusinessException(ErrorCode errorCode) {
        super(errorCode);
    }

    public BusinessException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public BusinessException(ErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }

    public BusinessException(ErrorCode errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }

    public BusinessException(ErrorCode errorCode, Object[] args) {
        super(errorCode, args);
    }

    public BusinessException(ErrorCode errorCode, Object[] args, Throwable cause) {
        super(errorCode, args, cause);
    }

    public static BusinessException of(ErrorCode errorCode, Object... args) {
        return new BusinessException(errorCode, args);
    }

    public BusinessException(String code, String message) {
        super(code, message, DEFAULT_HTTP_STATUS);
    }

    public BusinessException(String code, String message, int httpStatus) {
        super(code, message, httpStatus);
    }

    public BusinessException(String code, String message, Throwable cause) {
        super(code, message, DEFAULT_HTTP_STATUS, cause);
    }

    @Override
    public ErrorType getErrorType() {
        return ErrorType.BUSINESS;
    }
}
