package com.joyfe.concesionario;

import com.joyfe.concesionario.repository.BookRepository;
import com.joyfe.concesionario.repository.DealerhipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos de ejemplo al arrancar, mientras no tengamos base de datos (09.06).
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final BookRepository books;
    private final DealerhipRepository dealership;

    public DataLoader(BookRepository books, DealerhipRepository dealership) {
        this.books = books;
        this.dealership = dealership;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(books, dealership);
        log.info("Datos de ejemplo cargados: {} libros y {} concesionarios", books.count(), dealership.count());
    }
}
