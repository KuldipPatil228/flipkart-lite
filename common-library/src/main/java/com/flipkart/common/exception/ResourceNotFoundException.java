package com.flipkart.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a requested domain resource does not exist.
 */
public class ResourceNotFoundException extends AppException {

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
