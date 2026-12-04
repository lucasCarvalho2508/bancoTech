package com.lucascarvalho2508.bancotech.infrastructure.exception;

public class UserNotFound extends RuntimeException {
    public UserNotFound(String message) {
        super(message);
    }
}
