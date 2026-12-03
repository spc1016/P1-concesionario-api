package com.joyfe.concesionario.dto;

import com.joyfe.concesionario.model.FuelType;


public record CarRequest(
        String brand,
        String model,
        String licensePlate,
        int year,
        double price,
        FuelType fuelType,
        Long dealershipId
) {
}
