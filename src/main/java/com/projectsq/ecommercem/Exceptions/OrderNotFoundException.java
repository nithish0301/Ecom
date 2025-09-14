package com.projectsq.ecommercem.Exceptions;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("cannot find order with id " + orderId);
    }
}
