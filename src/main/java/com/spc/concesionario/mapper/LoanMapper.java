package com.spc.concesionario.mapper;

import com.spc.concesionario.dto.LoanResponse;
import com.spc.concesionario.model.Book;
import com.spc.concesionario.model.Loan;
import com.spc.concesionario.model.Member;
import org.springframework.stereotype.Component;

// Un DTO puede juntar datos de varias clases del modelo.
@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan, Book book, Member member) {
        return new LoanResponse(loan.isbn(), book.getTitle(), member.id(), member.name(),
                loan.loanDate(), loan.dueDate());
    }
}
