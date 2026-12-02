package com.joyfe.concesionario.dto;

import com.joyfe.concesionario.model.DealershipType;

// En el listado de socios no se muestra el email.
public record DealershipSummaryResponse(
        Long id,
        String name,
        String city,
        String phone,
        DealershipType type) {
}
