package com.corrvaltxmob.auth_service.infrastructure.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String m) {
        super(m);
    }
}
