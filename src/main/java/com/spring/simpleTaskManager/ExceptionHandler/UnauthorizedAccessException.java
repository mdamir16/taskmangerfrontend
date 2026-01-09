package com.spring.simpleTaskManager.ExceptionHandler;

public class UnauthorizedAccessException extends RuntimeException{
    public UnauthorizedAccessException(String message){
        super(message);
    }
}
