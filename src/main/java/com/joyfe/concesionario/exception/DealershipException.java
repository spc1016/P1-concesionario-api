package com.joyfe.concesionario.exception;

// Excepción base del dominio. Es unchecked (hereda de RuntimeException),
// como todas las que usaremos en Spring (07.04).
public abstract class DealershipException extends RuntimeException {

    protected DealershipException(String message) {
        super(message);
    }
}
