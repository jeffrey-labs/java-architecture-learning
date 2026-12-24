package com.acme.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Unified error response payload.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final String code;
    private final String message;
    private final String path;
    private final Instant timestamp;
    private final String detail;
    private final Map<String, String> fieldErrors;

    private ErrorResponse(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.path = builder.path;
        this.timestamp = builder.timestamp != null ? builder.timestamp : Instant.now();
        this.detail = builder.detail;
        this.fieldErrors = builder.fieldErrors == null || builder.fieldErrors.isEmpty()
                ? null
                : Collections.unmodifiableMap(new LinkedHashMap<>(builder.fieldErrors));
    }

    public static ErrorResponse of(String code, String message, String path) {
        return builder()
                .code(code)
                .message(message)
                .path(path)
                .build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getDetail() {
        return detail;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }

    public static final class Builder {
        private String code;
        private String message;
        private String path;
        private Instant timestamp;
        private String detail;
        private Map<String, String> fieldErrors;

        private Builder() {
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public Builder timestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        public Builder fieldErrors(Map<String, String> fieldErrors) {
            this.fieldErrors = fieldErrors;
            return this;
        }

        public ErrorResponse build() {
            return new ErrorResponse(this);
        }
    }
}
