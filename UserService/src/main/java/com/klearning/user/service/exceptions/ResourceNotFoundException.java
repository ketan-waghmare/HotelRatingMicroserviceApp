package com.klearning.user.service.exceptions;

public class ResourceNotFoundException extends RuntimeException{

    //extra properties that you want to manage you can add
    public ResourceNotFoundException() {
        super("Resource not found on server !!");
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
