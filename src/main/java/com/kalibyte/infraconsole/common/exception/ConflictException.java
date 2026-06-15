package com.kalibyte.infraconsole.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when there is a conflict with existing data.
 * Maps to HTTP 409 Conflict.
 */
public class ConflictException extends BaseException {

    private static final String ERROR_CODE = "CONFLICT";

    public ConflictException(String message) {
        super(message, HttpStatus.CONFLICT, ERROR_CODE);
    }
}

