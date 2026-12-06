package com.joyfe.concesionario.dto;

import com.joyfe.concesionario.model.DealershipType;

// En el listado de concesionarios solo se muestran los datos resumidos.
public record DealershipSummaryResponse(
        Long id,
        String name,
        String city,
        String phone,
        DealershipType type) {
}
