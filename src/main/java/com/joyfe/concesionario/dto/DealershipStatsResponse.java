package com.joyfe.concesionario.dto;

import com.joyfe.concesionario.model.FuelType;

import java.util.Map;

public record DealershipStatsResponse(
        Long dealershipId,
        String dealershipName,
        int totalCars,
        Map<FuelType, Long> carsByFuelType,
        double averagePrice,
        double averageYear
) {
}
