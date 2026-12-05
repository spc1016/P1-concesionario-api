package com.joyfe.concesionario.mapper;

import com.joyfe.concesionario.dto.CarRequest;
import com.joyfe.concesionario.dto.CarResponse;
import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.model.Car;
import org.springframework.stereotype.Component;

// Convierte entre la clase del modelo y los DTOs. Es el único sitio que conoce los dos lados.
@Component
public class CarMapper {

    public Car toEntity(Long id, CarRequest request) {
        return new Car(
                id,
                request.brand(),
                request.model(),
                request.licensePlate(),
                request.year(),
                request.price(),
                request.fuelType(),
                request.dealershipId()
        );
    }

    public CarResponse toResponse(Car car, String dealershipName) {
        return new CarResponse(
                car.id(),
                car.brand(),
                car.model(),
                car.licensePlate(),
                car.year(),
                car.price(),
                car.fuelType(),
                car.dealershipId(),
                dealershipName
        );
    }

    public CarSummaryResponse toSummary(Car car) {
        return new CarSummaryResponse(
                car.id(),
                car.brand(),
                car.model(),
                car.dealershipId()
        );
    }
}
