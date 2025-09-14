package com.projectsq.ecommercem.Exceptions;

public class ProductAlreadyExistsException extends RuntimeException {
    public ProductAlreadyExistsException(String title) {
        super("Product with title " + title + " already exists");
    }
}
