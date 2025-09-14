package com.projectsq.ecommercem.Exceptions;

public class CancelOrderException extends RuntimeException {
    public CancelOrderException(String message) {
        super(message);
    }
}
