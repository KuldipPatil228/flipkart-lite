package com.flipkart.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown for invalid client requests or business rule violations.
 */
public class BadRequestException extends AppException {

    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
