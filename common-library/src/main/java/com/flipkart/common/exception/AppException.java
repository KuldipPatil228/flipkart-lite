package com.flipkart.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Base application exception carrying an HTTP status code.
 */
@Getter
public class AppException extends RuntimeException {

    private final HttpStatus status;

    public AppException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
