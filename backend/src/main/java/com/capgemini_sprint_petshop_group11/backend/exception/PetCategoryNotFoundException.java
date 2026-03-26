package com.capgemini_sprint_petshop_group11.backend.exception;

public class PetCategoryNotFoundException extends RuntimeException {

    public  PetCategoryNotFoundException(String message) {
        super(message);
    }

}
