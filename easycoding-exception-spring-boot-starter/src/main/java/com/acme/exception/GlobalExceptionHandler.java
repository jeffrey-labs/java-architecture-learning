package com.acme.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Global fallback exception handler.
 */
@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE) // Lowest precedence so application-defined global exception handlers take priority
@ConditionalOnMissingBean
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final ExceptionProperties properties;

    public GlobalExceptionHandler(ExceptionProperties properties) {
        this.properties = properties;
    }

    @ExceptionHandler(BizException.class)
    public ResponseEntity<ErrorResponse> handleBizException(BizException ex, HttpServletRequest request) {
        String path = extractPath(request);
        if (properties.isLogBizException()) {
            log.warn("Business exception at [{}]: code={}, message={}", path, ex.getCode(), ex.getMessage());
        }
        ErrorResponse body = ErrorResponse.builder()
                .code(ex.getCode())
                .message(ex.getMessage())
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(ex.getHttpStatus()).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                      HttpServletRequest request) {
        return buildValidationResponse(ex, request);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ErrorResponse> handleBindException(BindException ex, HttpServletRequest request) {
        return buildValidationResponse(ex, request);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParam(MissingServletRequestParameterException ex,
                                                            HttpServletRequest request) {
        String path = extractPath(request);
        log.warn("Missing request parameter at [{}]: {}", path, ex.getParameterName());
        ErrorResponse body = ErrorResponse.builder()
                .code("PARAM_MISSING")
                .message("缺少必要请求参数: " + ex.getParameterName())
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleMessageNotReadable(HttpMessageNotReadableException ex,
                                                                  HttpServletRequest request) {
        String path = extractPath(request);
        log.warn("Request body not readable at [{}]: {}", path, ex.getMessage());
        ErrorResponse body = ErrorResponse.builder()
                .code("BODY_NOT_READABLE")
                .message("请求体格式错误或不可读")
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex,
                                                                  HttpServletRequest request) {
        String path = extractPath(request);
        log.warn("HTTP method not supported at [{}]: {}", path, ex.getMethod());
        ErrorResponse body = ErrorResponse.builder()
                .code("METHOD_NOT_ALLOWED")
                .message("不支持的请求方法: " + ex.getMethod())
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(body);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex,
                                                               HttpServletRequest request) {
        String path = extractPath(request);
        log.warn("Illegal argument at [{}]: {}", path, ex.getMessage());
        ErrorResponse body = ErrorResponse.builder()
                .code("ILLEGAL_ARGUMENT")
                .message(ex.getMessage() != null ? ex.getMessage() : "非法参数")
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
        String path = extractPath(request);
        log.error("Unhandled exception at [{}]", path, ex);
        ErrorResponse body = ErrorResponse.builder()
                .code(properties.getDefaultErrorCode())
                .message(properties.getDefaultErrorMessage())
                .path(path)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private ResponseEntity<ErrorResponse> buildValidationResponse(BindException ex, HttpServletRequest request) {
        String path = extractPath(request);
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage());
        }
        String message = fieldErrors.isEmpty() ? "参数校验失败" : fieldErrors.values().iterator().next();
        log.warn("Validation failed at [{}]: {}", path, fieldErrors);
        ErrorResponse body = ErrorResponse.builder()
                .code("PARAM_INVALID")
                .message(message)
                .path(path)
                .fieldErrors(fieldErrors)
                .detail(resolveDetail(ex))
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    private String extractPath(HttpServletRequest request) {
        return request != null ? request.getRequestURI() : null;
    }

    private String resolveDetail(Throwable ex) {
        if (properties.isIncludeStacktrace()) {
            StringWriter sw = new StringWriter();
            ex.printStackTrace(new PrintWriter(sw));
            return sw.toString();
        }
        if (properties.isIncludeDetail()) {
            return ex.getClass().getName() + ": " + ex.getMessage();
        }
        return null;
    }
}
