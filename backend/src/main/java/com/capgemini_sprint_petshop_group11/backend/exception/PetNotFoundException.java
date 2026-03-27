package com.capgemini_sprint_petshop_group11.backend.exception;


public class PetNotFoundException extends RuntimeException {
    public PetNotFoundException(String message) {
        super(message);
    }
}
