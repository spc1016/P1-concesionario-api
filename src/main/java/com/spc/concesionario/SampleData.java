package com.spc.concesionario;

import com.spc.concesionario.model.Book;
import com.spc.concesionario.model.Genre;
import com.spc.concesionario.model.Member;
import com.spc.concesionario.model.MembershipType;
import com.spc.concesionario.repository.BookRepository;
import com.spc.concesionario.repository.MemberRepository;

// Datos de prueba: los mismos libros y socios que en el módulo 04.
// Los id de los socios los da el repositorio (M001, M002, M003), como hará la BD.
public final class SampleData {

    private SampleData() {
    }

    public static void load(BookRepository books, MemberRepository members) {
        books.save(new Book("9788437604947", "Cien años de soledad", "Gabriel García Márquez", Genre.NOVEL, 2));
        books.save(new Book("9788424116378", "Don Quijote de la Mancha", "Miguel de Cervantes", Genre.NOVEL, 3));
        books.save(new Book("9788437602578", "Veinte poemas de amor", "Pablo Neruda", Genre.POETRY, 1));
        books.save(new Book("9788420671963", "El mundo de Sofía", "Jostein Gaarder", Genre.ESSAY, 0));
        books.save(new Book("9788467031744", "Sapiens", "Yuval Noah Harari", Genre.ESSAY, 4));
        members.save(new Member(members.nextId(), "Ana López", "ana@example.com", MembershipType.STUDENT));
        members.save(new Member(members.nextId(), "Luis Pérez", "luis@example.com", MembershipType.TEACHER));
        members.save(new Member(members.nextId(), "Eva Ruiz", "eva@example.com", MembershipType.VISITOR));
    }
}
