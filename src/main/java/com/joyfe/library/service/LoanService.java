package com.joyfe.library.service;

import com.joyfe.library.config.LibraryProperties;
import com.joyfe.library.exception.BookNotFoundException;
import com.joyfe.library.exception.LoanLimitExceededException;
import com.joyfe.library.exception.LoanNotFoundException;
import com.joyfe.library.exception.MemberNotFoundException;
import com.joyfe.library.exception.NoCopiesAvailableException;
import com.joyfe.library.model.Book;
import com.joyfe.library.model.Member;
import com.joyfe.library.repository.BookRepository;
import com.joyfe.library.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Préstamos por socio. Los límites de cada tipo de socio están en application.yml.
@Service
public class LoanService {

    private static final Logger log = LoggerFactory.getLogger(LoanService.class);

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LibraryProperties properties;
    private final Map<String, List<String>> activeLoans = new HashMap<>();   // memberId -> ISBN

    public LoanService(BookRepository bookRepository, MemberRepository memberRepository,
                       LibraryProperties properties) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.properties = properties;
    }

    public Book findBook(String isbn) {
        return bookRepository.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException(isbn));
    }

    public Member findMember(String memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));
    }

    public List<String> loansOf(String memberId) {
        findMember(memberId);   // comprueba que existe
        return List.copyOf(activeLoans.getOrDefault(memberId, List.of()));
    }

    public Book lend(String isbn, String memberId) {
        log.debug("Solicitud de préstamo: isbn={}, socio={}", isbn, memberId);
        Member member = findMember(memberId);
        Book book = findBook(isbn);
        List<String> current = activeLoans.computeIfAbsent(memberId, id -> new ArrayList<>());
        int maxLoans = properties.rulesFor(member.type()).maxLoans();   // el límite viene de la configuración
        if (current.size() >= maxLoans) {
            log.warn("Préstamo rechazado: {} ya tiene {} de {} préstamos", memberId, current.size(), maxLoans);
            throw new LoanLimitExceededException(memberId, maxLoans);
        }
        if (!book.isAvailable()) {
            log.warn("Préstamo rechazado: no quedan ejemplares de «{}»", book.getTitle());
            throw new NoCopiesAvailableException(book.getTitle());
        }
        book.lendCopy();
        current.add(isbn);
        return book;
    }

    public Book giveBack(String isbn, String memberId) {
        findMember(memberId);
        Book book = findBook(isbn);
        List<String> current = activeLoans.getOrDefault(memberId, new ArrayList<>());
        if (!current.remove(isbn)) {   // remove devuelve false si no estaba
            throw new LoanNotFoundException(isbn, memberId);
        }
        book.returnCopy();
        return book;
    }
}
