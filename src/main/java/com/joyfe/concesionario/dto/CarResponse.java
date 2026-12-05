package com.joyfe.concesionario.dto;


import com.joyfe.concesionario.model.FuelType;

public record CarResponse(
        Long id,
        String brand,
        String model,
        String licensePlate,
        int year,
        double price,
        FuelType fuelType,
        Long dealershipId,
        String dealershipName
) {
}
