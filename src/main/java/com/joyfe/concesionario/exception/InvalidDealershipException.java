package com.joyfe.concesionario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidDealershipException extends DealershipException {

    public InvalidDealershipException(String message) {
        super(message);
    }
}
