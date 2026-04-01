package com.capgemini_sprint_petshop_group11.backend.exception;

public class PetFoodNotFoundException extends RuntimeException {

    public  PetFoodNotFoundException(String message) {
        super(message);
    }
    
}