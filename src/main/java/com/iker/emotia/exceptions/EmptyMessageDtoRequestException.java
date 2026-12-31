package com.iker.emotia.exceptions;

public class EmptyMessageDtoRequestException extends RuntimeException {
    public EmptyMessageDtoRequestException(String message) {
        super(message);
    }
}
