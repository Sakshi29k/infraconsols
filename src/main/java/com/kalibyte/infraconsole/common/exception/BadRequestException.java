package com.kalibyte.infraconsole.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when request data is invalid or malformed.
 * Maps to HTTP 400 Bad Request.
 */
public class BadRequestException extends BaseException {

    private static final String ERROR_CODE = "BAD_REQUEST";

    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST, ERROR_CODE);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, HttpStatus.BAD_REQUEST, ERROR_CODE, cause);
    }
}
