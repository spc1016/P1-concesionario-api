package com.spc.concesionario.dto;

import com.spc.concesionario.model.DealershipType;

import java.time.LocalDate;

public record DealershipResponse(
        Long id,
        String name,
        String city,
        String address,
        String phone,
        int capacity,
        DealershipType type,
        LocalDate openingDate,
        boolean hasWorkshop) {
}
