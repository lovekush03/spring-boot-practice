package com.example.demo.Exception;

public class InvalidUserException extends Exception{
    public InvalidUserException() {
        super("User cannot be created due to Set Validations.....");
    }

    public InvalidUserException(String message) {
        super(message);
    }
}
