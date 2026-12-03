package com.joyfe.concesionario.service;

import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.mapper.CarMapper;
import com.joyfe.concesionario.model.FuelType;
import com.joyfe.concesionario.repository.CarRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Las reglas del catálogo. Recibe y devuelve DTOs; por dentro trabaja con Book.
// No sabe nada de HTTP: ni ResponseEntity, ni códigos de estado, ni URIs.
@Service
public class CarService {

    private static final Logger log = LoggerFactory.getLogger(CarService.class);

    private final CarRepository carRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository, CarMapper carMapper) {
        this.carRepository = carRepository;
        this.carMapper = carMapper;
    }

    public List<CarSummaryResponse> findAll(FuelType fuelType, int year, String licensePlate) {
        return carRepository.findAll().stream()
                .filter(car -> fuelType == null ||car.fuelType() == fuelType)
                .filter(car -> year <= 0 || car.year() == year)
                .filter(car -> licensePlate == null || car.licensePlate() == licensePlate)
                .map(carMapper::toSummary)
                .toList();
    }

    /*public CarResponse findByIsbn(String isbn) {
        return bookMapper.toResponse(getBook(isbn));
    }

    public CarResponse create(CarRequest request) {
        if (bookRepository.findById(request.isbn()).isPresent()) {
            throw new CarAlreadyExistsException(request.isbn());
        }
        Book saved = bookRepository.save(bookMapper.toEntity(request));
        log.info("Alta de libro: {}", saved);
        return bookMapper.toResponse(saved);
    }

    public CarResponse replace(String isbn, CarRequest request) {
        getBook(isbn);   // comprueba que existe
        return bookMapper.toResponse(bookRepository.save(bookMapper.toEntity(request)));
    }

    public void delete(String isbn) {
        if (!bookRepository.deleteById(isbn)) {
            throw new CarNotFoundException(isbn);
        }
        log.info("Baja de libro: {}", isbn);
    }

    private Book getBook(String isbn) {
        return bookRepository.findById(isbn)
                .orElseThrow(() -> new CarNotFoundException(isbn));
    }*/
}
