package com.easycoding.exception;

/**
 * Unified base exception encapsulating error code, HTTP status code, i18n message key/args, and error type.
 */
public abstract class BaseException extends RuntimeException {
    private final String code;
    private final String messageKey;
    private final Object[] args;
    private final int httpStatus;
    private final boolean customMessage;

    protected BaseException(ErrorCode errorCode) {
        this(errorCode.getCode(), errorCode.getMessageKey(), null, errorCode.getMessage(), errorCode.getHttpStatus(), false, null);
    }

    protected BaseException(ErrorCode errorCode, String message) {
        this(errorCode.getCode(), errorCode.getMessageKey(), null, message, errorCode.getHttpStatus(), true, null);
    }

    protected BaseException(ErrorCode errorCode, Throwable cause) {
        this(errorCode.getCode(), errorCode.getMessageKey(), null, errorCode.getMessage(), errorCode.getHttpStatus(), false, cause);
    }

    protected BaseException(ErrorCode errorCode, String message, Throwable cause) {
        this(errorCode.getCode(), errorCode.getMessageKey(), null, message, errorCode.getHttpStatus(), true, cause);
    }

    protected BaseException(ErrorCode errorCode, Object[] args) {
        this(errorCode.getCode(), errorCode.getMessageKey(), args, errorCode.getMessage(), errorCode.getHttpStatus(), false, null);
    }

    protected BaseException(ErrorCode errorCode, Object[] args, Throwable cause) {
        this(errorCode.getCode(), errorCode.getMessageKey(), args, errorCode.getMessage(), errorCode.getHttpStatus(), false, cause);
    }

    protected BaseException(String code, String message, int httpStatus) {
        this(code, "error." + code, null, message, httpStatus, true, null);
    }

    protected BaseException(String code, String message, int httpStatus, Throwable cause) {
        this(code, "error." + code, null, message, httpStatus, true, cause);
    }

    protected BaseException(String code, String messageKey, Object[] args, String message,
                            int httpStatus, boolean customMessage, Throwable cause) {
        super(message, cause);
        this.code = code;
        this.messageKey = messageKey;
        this.args = args != null ? args.clone() : null;
        this.httpStatus = httpStatus;
        this.customMessage = customMessage;
    }

    public String getCode() {
        return code;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public Object[] getArgs() {
        return args != null ? args.clone() : null;
    }

    public int getHttpStatus() {
        return httpStatus;
    }

    public boolean isCustomMessage() {
        return customMessage;
    }

    public abstract ErrorType getErrorType();
}
