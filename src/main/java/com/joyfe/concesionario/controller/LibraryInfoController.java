package com.joyfe.concesionario.controller;

import com.joyfe.concesionario.config.LibraryProperties;
import com.joyfe.concesionario.repository.BookRepository;
import com.spc.concesionario.repository.MemberRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryInfoController {

    // Lo que devuelve el endpoint. Jackson convierte cada componente del record en un campo JSON.
    public record LibraryInfo(String name, int books, int members) {
    }

    private final LibraryProperties properties;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public LibraryInfoController(LibraryProperties properties, BookRepository bookRepository,
                                 MemberRepository memberRepository) {
        this.properties = properties;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @GetMapping("/api/v1/library")
    public LibraryInfo info() {
        return new LibraryInfo(properties.name(), bookRepository.count(), memberRepository.count());
    }
}
