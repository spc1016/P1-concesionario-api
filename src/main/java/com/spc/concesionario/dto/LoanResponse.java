package com.spc.concesionario.dto;

import java.time.LocalDate;

// El préstamo tal como lo ve el cliente: con el título y el nombre, no solo los identificadores.
public record LoanResponse(String isbn, String title, String memberId, String memberName,
                           LocalDate loanDate, LocalDate dueDate) {
}
