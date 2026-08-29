package com.example.learningSpringBoot.exception;

/**
 * Generic exception for duplicate/unique-field violations.
 * Keeps only an errorCode besides message; response DTO carries field/resource info.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
