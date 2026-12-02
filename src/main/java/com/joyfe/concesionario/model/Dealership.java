package com.joyfe.concesionario.model;

import java.time.LocalDate;

// Record: clase inmutable con constructor, accesores, equals, hashCode y
// toString generados. El constructor compacto valida los datos.
public record Dealership(
        Long id,
        String name,
        String city,
        String address,
        String phone,
        int capacity,
        DealershipType type,
        LocalDate openingDate,
        boolean hasWorkshop) {

    public Dealership {
        if (id == null || id.toString().isBlank()) {
            throw new IllegalArgumentException("El socio necesita un id");
        }
        if (phone.length() < 9|| phone.length() > 15) {
            throw new IllegalArgumentException("Numero no válido: " + phone);
        }
        name = name.strip();
    }

    public String displayName() {
        return name + " (" + type + ")";
    }
}
