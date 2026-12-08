package com.insurtech.insurancecore.customer.api.exception;

import java.util.UUID;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(UUID id) {
        super("No se encontró un cliente con el ID: " + id);
    }
}