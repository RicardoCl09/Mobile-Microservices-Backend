package com.corrvaltxmob.auth_service.infrastructure.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String m) {
        super(m);
    }

}
