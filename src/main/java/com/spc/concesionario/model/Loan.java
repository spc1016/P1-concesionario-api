package com.spc.concesionario.model;

import java.time.LocalDate;

public record Loan(String isbn, String memberId, LocalDate loanDate, LocalDate dueDate) {
}
