package com.joyfe.concesionario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CarNotFoundException extends DealershipException {

    public CarNotFoundException(Long carId) {
        super("No existe ningún coche con id " + carId);
    }

    public CarNotFoundException(String licensePlate) {
        super("No existe ningún coche con matrícula " + licensePlate);
    }
}
