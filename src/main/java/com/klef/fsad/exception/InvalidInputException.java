package com.klef.fsad.exception;


public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message){
        super(message);
    }
}