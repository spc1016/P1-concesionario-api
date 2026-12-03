package com.joyfe.concesionario.model;

public record Car(
        Long id,
        String brand,
        String model,
        String licensePlate,
        int year,
        double price,
        FuelType fuelType,
        Long dealershipId
) {

    public Car {
        if(id == null || id <= 0){
          throw new IllegalArgumentException("El coche necesita un id");
        }
    }

    public String displayName() { return brand + " " + model;}
}
