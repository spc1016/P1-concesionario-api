package com.joyfe.library.model;

import java.time.LocalDate;

public record Loan(String isbn, String memberId, LocalDate loanDate, LocalDate dueDate) {
}
