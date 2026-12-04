package com.joyfe.concesionario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CarAlreadyExistsException extends DealershipException {

    public CarAlreadyExistsException(String licensePlate) {
        super("Ya existe un coche con la matrícula " + licensePlate);
    }
}
