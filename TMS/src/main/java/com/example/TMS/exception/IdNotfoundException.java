package com.example.TMS.exception;

public class IdNotfoundException extends GlobalExceptionHandler {
    public IdNotfoundException(String invalidId) {
        super(invalidId);
    }
}
