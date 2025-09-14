package com.projectsq.ecommercem.Exceptions;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(Long id) {
        super("cannot find customer with id " + id);
    }
}
