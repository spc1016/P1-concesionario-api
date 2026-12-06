package com.joyfe.concesionario.service;

import com.joyfe.concesionario.dto.CarRequest;
import com.joyfe.concesionario.dto.CarResponse;
import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.exception.CarAlreadyExistsException;
import com.joyfe.concesionario.exception.CarNotFoundException;
import com.joyfe.concesionario.exception.DealershipNotFoundException;
import com.joyfe.concesionario.exception.InvalidCarException;
import com.joyfe.concesionario.mapper.CarMapper;
import com.joyfe.concesionario.model.Car;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.FuelType;
import com.joyfe.concesionario.repository.CarRepository;
import com.joyfe.concesionario.repository.DealershipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// Las reglas del catálogo de coches. Recibe y devuelve DTOs; por dentro trabaja con Car.
// No sabe nada de HTTP: ni ResponseEntity, ni códigos de estado, ni URIs.
@Service
public class CarService {

    private static final Logger log = LoggerFactory.getLogger(CarService.class);

    private final CarRepository carRepository;
    private final DealershipRepository dealershipRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository, DealershipRepository dealershipRepository, CarMapper carMapper) {
        this.carRepository = carRepository;
        this.dealershipRepository = dealershipRepository;
        this.carMapper = carMapper;
    }

    public List<CarSummaryResponse> findAll(FuelType fuelType, Integer year, String licensePlate) {
        return carRepository.findAll().stream()
                .filter(car -> fuelType == null || car.fuelType() == fuelType)
                .filter(car -> year == null || car.year() == year)
                .filter(car -> licensePlate == null || car.licensePlate().equalsIgnoreCase(licensePlate))
                .map(carMapper::toSummary)
                .toList();
    }

    public List<CarSummaryResponse> findByDealershipId(Long dealershipId) {
        getDealership(dealershipId);
        return carRepository.findAll().stream()
                .filter(car -> car.dealershipId().equals(dealershipId))
                .map(carMapper::toSummary)
                .toList();
    }

    public CarResponse findById(Long id) {
        Car car = getCar(id);
        Dealership dealership = getDealership(car.dealershipId());
        return carMapper.toResponse(car, dealership.name());
    }

    public CarResponse create(CarRequest request) {
        validateCar(request);
        Dealership dealership = getDealership(request.dealershipId());

        if (carRepository.findByLicensePlate(request.licensePlate()).isPresent()) {
            throw new CarAlreadyExistsException(request.licensePlate());
        }
        Car saved = carRepository.save(carMapper.toEntity(carRepository.nextId(), request));
        log.info("Alta de coche: {}", saved);
        return carMapper.toResponse(saved, dealership.name());
    }

    public CarResponse replace(Long id, CarRequest request) {
        getCar(id);   // comprueba que existe
        validateCar(request);
        Dealership dealership = getDealership(request.dealershipId());

        carRepository.findByLicensePlate(request.licensePlate())
                .filter(other -> !other.id().equals(id))
                .ifPresent(other -> {
                    throw new CarAlreadyExistsException(request.licensePlate());
                });

        Car updated = carRepository.save(carMapper.toEntity(id, request));
        return carMapper.toResponse(updated, dealership.name());
    }

    public void delete(Long id) {
        getCar(id);
        carRepository.deleteById(id);
    }

    private Car getCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    private Dealership getDealership(Long dealershipId) {
        return dealershipRepository.findById(dealershipId)
                .orElseThrow(() -> new DealershipNotFoundException(dealershipId));
    }

    private void validateCar(CarRequest request) {
        if (request.brand() == null || request.brand().isBlank()) {
            throw new InvalidCarException("La marca del coche es obligatoria");
        }
        if (request.model() == null || request.model().isBlank()) {
            throw new InvalidCarException("El modelo del coche es obligatorio");
        }
        if (request.licensePlate() == null || request.licensePlate().isBlank()) {
            throw new InvalidCarException("La matrícula del coche es obligatoria");
        }
        int currentYear = LocalDate.now().getYear();
        if (request.year() < 1900 || request.year() > currentYear) {
            throw new InvalidCarException("El año debe estar entre 1900 y " + currentYear);
        }
        if (request.price() <= 0) {
            throw new InvalidCarException("El precio debe ser mayor que 0");
        }
        if (request.fuelType() == null) {
            throw new InvalidCarException("El tipo de combustible es obligatorio");
        }
        if (request.dealershipId() == null) {
            throw new InvalidCarException("El id del concesionario es obligatorio");
        }
    }
}
