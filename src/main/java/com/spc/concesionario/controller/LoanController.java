package com.spc.concesionario.controller;

import com.spc.concesionario.dto.LoanRequest;
import com.spc.concesionario.dto.LoanResponse;
import com.spc.concesionario.service.LoanDesk;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Sin try/catch: las excepciones del servicio llevan su código de estado (provisional hasta 07.05).
@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {

    private final LoanDesk loanDesk;

    public LoanController(LoanDesk loanDesk) {
        this.loanDesk = loanDesk;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse create(@RequestBody LoanRequest request) {
        return loanDesk.checkout(request);
    }
}
