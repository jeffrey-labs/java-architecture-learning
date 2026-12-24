package com.acme.exception;

/**
 * Unified error code interface for business modules to extend (e.g., via enums).
 */
public interface ErrorCode {

    /**
     * Business error code (e.g., USER_NOT_FOUND, ORDER_001).
     */
    String getCode();

    /**
     * Default caller-facing error message.
     */
    String getMessage();

    /**
     * Corresponding HTTP status code, defaults to 400 Bad Request.
     */
    default int getHttpStatus() {
        return 400;
    }
}
