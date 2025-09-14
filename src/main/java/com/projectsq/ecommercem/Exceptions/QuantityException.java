package com.projectsq.ecommercem.Exceptions;

public class QuantityException extends RuntimeException {
    public QuantityException(int quantity,String tile) {
        super("Not enough items avialable"+"\navailable quantity: "+quantity + "for prod: "+tile);
    }
}
