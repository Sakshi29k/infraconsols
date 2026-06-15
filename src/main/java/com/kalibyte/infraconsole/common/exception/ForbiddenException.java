package com.kalibyte.infraconsole.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when a user is not authorized to perform an action.
 * Maps to HTTP 403 Forbidden.
 */
public class ForbiddenException extends BaseException {

    private static final String ERROR_CODE = "FORBIDDEN";

    public ForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN, ERROR_CODE);
    }
}
