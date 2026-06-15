package com.kalibyte.infraconsole.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when a business rule or constraint is violated.
 * Maps to HTTP 422 Unprocessable Entity.
 */
public class BusinessException extends BaseException {

    private static final String ERROR_CODE = "BUSINESS_ERROR";

    public BusinessException(String message) {
        super(message, HttpStatus.UNPROCESSABLE_CONTENT, ERROR_CODE);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, HttpStatus.UNPROCESSABLE_CONTENT, ERROR_CODE, cause);
    }
}