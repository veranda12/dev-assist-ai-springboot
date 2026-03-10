package com.one.devassists_ai.exception;

import org.springframework.http.HttpStatus;

public final class ForbiddenException extends ApiException{
    public ForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN, "FORBIDDEN");
    }
}
