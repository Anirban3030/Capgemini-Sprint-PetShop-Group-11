package com.capgemini_sprint_petshop_group11.backend.exception;

public class AddressNotFoundException extends RuntimeException {
    public AddressNotFoundException(String message) {
        super(message);
    }

}
