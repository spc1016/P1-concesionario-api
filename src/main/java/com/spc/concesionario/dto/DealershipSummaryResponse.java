package com.spc.concesionario.dto;

import com.spc.concesionario.model.DealershipType;

// En el listado de socios no se muestra el email.
public record DealershipSummaryResponse(
        Long id,
        String name,
        String city,
        String phone,
        DealershipType type) {
}
