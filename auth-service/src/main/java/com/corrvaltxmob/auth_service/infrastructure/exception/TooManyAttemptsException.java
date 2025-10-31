package com.corrvaltxmob.auth_service.infrastructure.exception;

public class TooManyAttemptsException extends RuntimeException {
    public TooManyAttemptsException(String message) {
        super(message);
    }

}
