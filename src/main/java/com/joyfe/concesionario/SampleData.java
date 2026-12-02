package com.joyfe.concesionario;

import com.joyfe.concesionario.model.Book;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.DealershipType;
import com.joyfe.concesionario.model.Genre;
import com.joyfe.concesionario.repository.BookRepository;
import com.joyfe.concesionario.repository.DealerhipRepository;

import java.time.LocalDate;

// Datos de prueba: los mismos libros y concesionarios.
// Los id de los concesionarios los da el repositorio, como hará la BD.
public final class SampleData {

    private SampleData() {
    }

    public static void load(BookRepository books, DealerhipRepository dealerships) {
        books.save(new Book("9788437604947", "Cien años de soledad", "Gabriel García Márquez", Genre.NOVEL, 2));
        books.save(new Book("9788424116378", "Don Quijote de la Mancha", "Miguel de Cervantes", Genre.NOVEL, 3));
        books.save(new Book("9788437602578", "Veinte poemas de amor", "Pablo Neruda", Genre.POETRY, 1));
        books.save(new Book("9788420671963", "El mundo de Sofía", "Jostein Gaarder", Genre.ESSAY, 0));
        books.save(new Book("9788467031744", "Sapiens", "Yuval Noah Harari", Genre.ESSAY, 4));
        dealerships.save(new Dealership(dealerships.nextId(), "AutoMadrid Centro", "Madrid", "Calle de Alcalá 120", "912345678", 50, DealershipType.OFFICIAL, LocalDate.of(2015, 3, 10), true));
        dealerships.save(new Dealership(dealerships.nextId(), "MotorSur", "Sevilla", "Av. de Andalucía 45", "954123456", 35, DealershipType.MULTIBRAND, LocalDate.of(2018, 7, 22), true));
        dealerships.save(new Dealership(dealerships.nextId(), "Ocasión Norte", "Bilbao", "Gran Vía 80", "944987654", 20, DealershipType.USED, LocalDate.of(2021, 11, 5), false));
        dealerships.save(new Dealership(dealerships.nextId(), "Concesionario Alcalá", "Madrid", "Calle de Alcalá 402", "945962304", 65, DealershipType.MULTIBRAND, LocalDate.of(2002, 2, 17), true));
        dealerships.save(new Dealership(dealerships.nextId(), "Sol Motores", "Málaga", "Calle Ibiza 3", "945762201", 40, DealershipType.MULTIBRAND, LocalDate.of(2019, 7, 4), true));
    }
}
