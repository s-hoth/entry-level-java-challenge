package com.challenge.api.exception;

/**
 * Exception thrown when an Employee with the specified UUID is not found.
 */
public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
