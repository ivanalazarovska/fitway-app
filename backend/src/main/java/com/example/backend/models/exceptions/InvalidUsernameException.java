package com.example.backend.models.exceptions;

public class InvalidUsernameException extends RuntimeException{
    public InvalidUsernameException(String username) {
        super(String.format("Username %s doesn't exist", username));
    }
}
