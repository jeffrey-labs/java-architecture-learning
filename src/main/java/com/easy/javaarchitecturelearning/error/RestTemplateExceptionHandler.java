package com.easy.javaarchitecturelearning.error;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;


@RestControllerAdvice
public class RestTemplateExceptionHandler {

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<String> handleTimeout(ResourceAccessException ex) {
        // Log the error
//        log.warn("External service call timeout", ex);
        return ResponseEntity.status(504).body("Service unavailable, please try later.");
    }
}