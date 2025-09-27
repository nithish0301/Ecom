package com.projectsq.ecommercem.Exceptions;

public class CustomerAlreadyException extends RuntimeException {
public CustomerAlreadyException(String email) {
    super("Customer with email " + email + " already exists");
}
}
