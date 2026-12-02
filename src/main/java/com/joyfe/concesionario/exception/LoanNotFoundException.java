package com.joyfe.concesionario.exception;

public class LoanNotFoundException extends LibraryException {

    public LoanNotFoundException(String isbn, String memberId) {
        super("El socio " + memberId + " no tiene prestado el libro " + isbn);
    }
}
