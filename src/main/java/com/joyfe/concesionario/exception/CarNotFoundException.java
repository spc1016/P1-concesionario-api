package com.joyfe.concesionario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Provisional hasta 07.05: un 404 cuando sale esta excepción de un controller.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class CarNotFoundException extends DealershipException {

    public CarNotFoundException(Long carId) {
        super("No existe ningún coche con id " + carId);
    }
}
