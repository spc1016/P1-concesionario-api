package com.spc.concesionario.service;

import com.spc.concesionario.config.LibraryProperties;
import com.spc.concesionario.dto.LoanRequest;
import com.spc.concesionario.dto.LoanResponse;
import com.spc.concesionario.mapper.LoanMapper;
import com.spc.concesionario.model.Book;
import com.spc.concesionario.model.Loan;
import com.spc.concesionario.model.Member;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

// El mostrador de préstamos: presta, calcula la fecha de devolución y emite justificantes.
@Service
public class LoanDesk {

    private static final Logger log = LoggerFactory.getLogger(LoanDesk.class);

    private final LoanService loanService;
    private final FineService fineService;
    private final Clock clock;
    private final ObjectProvider<LoanReceipt> receipts;
    private final LibraryProperties properties;
    private final LoanMapper loanMapper;

    public LoanDesk(LoanService loanService, FineService fineService, Clock clock,
                    ObjectProvider<LoanReceipt> receipts, LibraryProperties properties, LoanMapper loanMapper) {
        this.loanService = loanService;
        this.fineService = fineService;
        this.clock = clock;
        this.receipts = receipts;
        this.properties = properties;
        this.loanMapper = loanMapper;
    }

    // Para el API: recibe y devuelve DTOs
    public LoanResponse checkout(LoanRequest request) {
        Loan loan = checkout(request.isbn(), request.memberId());
        return loanMapper.toResponse(loan, loanService.findBook(loan.isbn()), loanService.findMember(loan.memberId()));
    }

    public Loan checkout(String isbn, String memberId) {
        Member member = loanService.findMember(memberId);
        loanService.lend(isbn, memberId);
        LocalDate today = LocalDate.now(clock);
        Loan loan = new Loan(isbn, memberId, today, today.plusDays(properties.rulesFor(member.type()).loanDays()));
        log.info("Préstamo registrado: {} a {}, devolver antes del {}", isbn, memberId, loan.dueDate());
        return loan;
    }

    public List<String> receipt(List<Loan> loans) {
        LoanReceipt receipt = receipts.getObject();   // uno nuevo en cada llamada
        receipt.addLine("Justificante de préstamo");
        for (Loan loan : loans) {
            Book book = loanService.findBook(loan.isbn());
            receipt.addLine(book.getTitle() + " -> devolver antes del " + loan.dueDate());
        }
        return receipt.lines();
    }

    public int fineOnReturn(Loan loan, LocalDate returnDate) {
        long daysLate = ChronoUnit.DAYS.between(loan.dueDate(), returnDate);
        return fineService.fineCents(loan.memberId(), daysLate, false);
    }
}
