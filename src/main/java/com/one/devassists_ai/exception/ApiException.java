package com.one.devassists_ai.exception;

import org.springframework.http.HttpStatus;

public sealed class ApiException extends RuntimeException
        permits ResourceNotFoundException,
        BadRequestException,
        ConflictException,
        ForbiddenException {

        private final HttpStatus httpStatus;
        private final String errorCode;

        public ApiException(String message, HttpStatus httpStatus, String errorCode) {
            super(message);
            this.httpStatus = httpStatus;
            this.errorCode = errorCode;
        }

        public HttpStatus getHttpStatus() {
            return httpStatus;
        }

        public String getErrorCode() {
            return errorCode;
        }
}
