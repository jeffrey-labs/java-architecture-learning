package com.easycoding.exception;

/**
 * Legacy business exception kept for backward compatibility; prefer {@link BusinessException} for new code.
 */
@Deprecated
public class BizException extends BusinessException {
    public BizException(ErrorCode errorCode) {
        super(errorCode);
    }

    public BizException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public BizException(String code, String message) {
        super(code, message);
    }
}
