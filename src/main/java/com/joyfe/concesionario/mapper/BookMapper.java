package com.joyfe.concesionario.mapper;

import com.joyfe.concesionario.dto.BookRequest;
import com.joyfe.concesionario.dto.BookResponse;
import com.joyfe.concesionario.dto.BookSummaryResponse;
import com.joyfe.concesionario.model.Book;
import org.springframework.stereotype.Component;

// Convierte entre la clase del modelo y los DTOs. Es el único sitio que conoce los dos lados.
@Component
public class BookMapper {

    public Book toEntity(BookRequest request) {
        return new Book(request.isbn(), request.title(), request.author(), request.genre(), request.copies());
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getGenre().getLabel(),
                book.getAvailableCopies(),
                book.isAvailable());
    }

    public BookSummaryResponse toSummary(Book book) {
        return new BookSummaryResponse(book.getIsbn(), book.getTitle(), book.isAvailable());
    }
}
