package com.joyfe.concesionario.repository;

import com.joyfe.concesionario.model.Car;
import com.joyfe.concesionario.model.FuelType;

import java.util.List;
import java.util.Optional;

public interface CarRepository extends Repository<Car, Long> {

    Long nextId();

    List<Car> findByFuel(FuelType fuelType);

    List<Car> findByYear(int year);

    Optional<Car> findByLicensePlate(String licensePlate);
}
