package com.capgemini_sprint_petshop_group11.backend.exception;

// import java.util.HashMap;
// import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    // @ExceptionHandler(MethodArgumentNotValidException.class)
    // public Map<String, String>
    // handleValidationExceptions(MethodArgumentNotValidException ex) {
    // Map<String, String> errorMap = new HashMap<>();

    // ex.getFieldErrors().forEach(error -> {
    // errorMap.put(error.getField(), error.getDefaultMessage());
    // });

    // return errorMap;

    // }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(Exception ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGlobalException(Exception ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // @ExceptionHandler(AddressNotFoundException.class)
    // public Map<String, String> AddressNotFoundException(AddressNotFoundException
    // exp) {

    // Map<String, String> erroMap = new HashMap<>();
    // erroMap.put("error message:", exp.getMessage());
    // return erroMap;

    // }

    // @ExceptionHandler(EmployeeNotFoundException.class)
    // public Map<String, String>
    // EmployeeNotFoundException(EmployeeNotFoundException exp) {

    // Map<String, String> erroMap = new HashMap<>();
    // erroMap.put("error message:", exp.getMessage());
    // return erroMap;

    // }
}
