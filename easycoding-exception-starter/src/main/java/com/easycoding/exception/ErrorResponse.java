package com.easycoding.exception;

import java.time.Instant;

public record ErrorResponse(ErrorType type, String code, String message, String path, Instant timestamp) {
    public static ErrorResponse of(ErrorType type, String code, String message, String path) {
        return new ErrorResponse(type, code, message, path, Instant.now());
    }

    public static ErrorResponse of(String code, String message, String path) {
        return new ErrorResponse(ErrorType.BUSINESS, code, message, path, Instant.now());
    }
}
