package com.corrvaltxmob.agent_service.infrastructure.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String m) {
        super(m);
    }
}
