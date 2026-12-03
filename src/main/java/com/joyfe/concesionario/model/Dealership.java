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
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El concesionario necesita un id");
        }
    }

    public String displayName() {
        return name + " (" + type + ")";
    }
}
