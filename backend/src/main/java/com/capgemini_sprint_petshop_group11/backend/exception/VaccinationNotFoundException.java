package com.capgemini_sprint_petshop_group11.backend.exception;

public class VaccinationNotFoundException extends RuntimeException {
    public VaccinationNotFoundException(String message) {
        super(message);
    }
}