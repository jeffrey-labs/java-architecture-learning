package com.easycoding.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;

@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE) // Lowest precedence so application-defined global exception handlers take priority
@ConditionalOnMissingBean
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final ExceptionProperties properties;
    private final ErrorMessageResolver messageResolver;

    public GlobalExceptionHandler(ExceptionProperties properties) {
        this(properties, new ErrorMessageResolver(properties));
    }

    public GlobalExceptionHandler(ExceptionProperties properties, ErrorMessageResolver messageResolver) {
        this.properties = properties;
        this.messageResolver = messageResolver;
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException ex, HttpServletRequest req) {
        Locale locale = messageResolver.resolveLocale(req);
        String msg = messageResolver.resolveExceptionMessage(ex, locale);
        log.warn("Business exception [{}] at {}: {}", ex.getCode(), req.getRequestURI(), msg);
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ErrorResponse.of(ErrorType.BUSINESS, ex.getCode(), msg, req.getRequestURI()));
    }

    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ErrorResponse> handleSystem(SystemException ex, HttpServletRequest req) {
        Locale locale = messageResolver.resolveLocale(req);
        log.error("System exception [{}] at {}: {}", ex.getCode(), req.getRequestURI(), ex.getMessage(), ex);
        String msg = properties.isExposeInternalMessage()
                ? messageResolver.resolveExceptionMessage(ex, locale)
                : messageResolver.resolveSystemDefaultMessage(locale);
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ErrorResponse.of(ErrorType.SYSTEM, ex.getCode(), msg, req.getRequestURI()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Locale locale = messageResolver.resolveLocale(req);
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .orElseGet(() -> messageResolver.resolveValidationDefaultMessage(locale));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.of(ErrorType.BUSINESS, "VALIDATION_ERROR", msg, req.getRequestURI()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnknown(Exception ex, HttpServletRequest req) {
        Locale locale = messageResolver.resolveLocale(req);
        log.error("Unhandled exception at {}", req.getRequestURI(), ex);
        String msg = properties.isExposeInternalMessage()
                ? ex.getMessage()
                : messageResolver.resolveSystemDefaultMessage(locale);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.of(ErrorType.SYSTEM, SystemErrorCode.INTERNAL_ERROR.getCode(), msg, req.getRequestURI()));
    }
}