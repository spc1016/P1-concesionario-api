package com.joyfe.concesionario.dto;


public record CarSummaryResponse(
        Long id,
        String brand,
        String model,
        Long dealershipId
) {
}
