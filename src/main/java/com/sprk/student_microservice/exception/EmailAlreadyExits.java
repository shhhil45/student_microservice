package com.sprk.student_microservice.exception;


public class EmailAlreadyExits extends RuntimeException {
    public EmailAlreadyExits(String message) {
        super(message);
    }
}
