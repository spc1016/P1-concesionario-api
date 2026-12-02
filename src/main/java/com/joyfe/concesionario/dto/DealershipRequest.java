package com.joyfe.concesionario.dto;

import com.joyfe.concesionario.model.DealershipType;

// Alta de concesionario: el id no viene en la petición, lo asigna el servidor
// y la fecha de apertura se asigna automaticamente.
public record DealershipRequest(
        String name,
        String city,
        String address,
        String phone,
        int capacity,
        DealershipType type,
        boolean hasWorkshop) {
}
