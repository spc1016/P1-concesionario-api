package com.joyfe.concesionario.service;

import com.joyfe.concesionario.dto.BookRequest;
import com.joyfe.concesionario.dto.BookResponse;
import com.joyfe.concesionario.dto.BookSummaryResponse;
import com.joyfe.concesionario.exception.BookAlreadyExistsException;
import com.joyfe.concesionario.exception.BookNotFoundException;
import com.joyfe.concesionario.mapper.BookMapper;
import com.joyfe.concesionario.model.Book;
import com.joyfe.concesionario.model.Genre;
import com.joyfe.concesionario.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Las reglas del catálogo. Recibe y devuelve DTOs; por dentro trabaja con Book.
// No sabe nada de HTTP: ni ResponseEntity, ni códigos de estado, ni URIs.
@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public List<BookSummaryResponse> findAll(Genre genre, Boolean available) {
        return bookRepository.findAll().stream()
                .filter(book -> genre == null || book.getGenre() == genre)
                .filter(book -> available == null || book.isAvailable() == available)
                .map(bookMapper::toSummary)
                .toList();
    }

    public BookResponse findByIsbn(String isbn) {
        return bookMapper.toResponse(getBook(isbn));
    }

    public BookResponse create(BookRequest request) {
        if (bookRepository.findById(request.isbn()).isPresent()) {
            throw new BookAlreadyExistsException(request.isbn());
        }
        Book saved = bookRepository.save(bookMapper.toEntity(request));
        log.info("Alta de libro: {}", saved);
        return bookMapper.toResponse(saved);
    }

    public BookResponse replace(String isbn, BookRequest request) {
        getBook(isbn);   // comprueba que existe
        return bookMapper.toResponse(bookRepository.save(bookMapper.toEntity(request)));
    }

    public void delete(String isbn) {
        if (!bookRepository.deleteById(isbn)) {
            throw new BookNotFoundException(isbn);
        }
        log.info("Baja de libro: {}", isbn);
    }

    private Book getBook(String isbn) {
        return bookRepository.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException(isbn));
    }
}
