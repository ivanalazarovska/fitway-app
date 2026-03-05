package com.example.backend.models.exceptions;

public class InvalidArgumentsException extends RuntimeException {
    public InvalidArgumentsException() {
        super("Please enter all data");
    }
}
