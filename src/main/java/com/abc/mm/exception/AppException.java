package com.abc.mm.exception;

import org.springframework.http.HttpStatus;


public class AppException extends RuntimeException {
    private HttpStatus status;
    private String message;
    public AppException(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
    public AppException(String msg,HttpStatus status, String message) {
        super(msg);
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
