package com.nihal.practice_35.__21.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException{
    HttpStatus status;
    String message;

    public CustomException(HttpStatus status,String message){
        this.status=status;
        this.message=message;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public void setMessage(String message) {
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
