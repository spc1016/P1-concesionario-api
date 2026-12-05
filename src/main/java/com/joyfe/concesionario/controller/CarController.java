package com.joyfe.concesionario.controller;

import com.joyfe.concesionario.dto.CarRequest;
import com.joyfe.concesionario.dto.CarResponse;
import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.model.FuelType;
import com.joyfe.concesionario.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

// Solo HTTP: lee la petición, llama al servicio y construye la respuesta.
// Ya no conoce el repositorio ni el mapper.
@RestController
@RequestMapping("/api/v1/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<CarSummaryResponse> findAll(@RequestParam(required = false) FuelType fuelType,
                                            @RequestParam(required = false) Integer year,
                                            @RequestParam(required = false) String licensePlate) {
        return carService.findAll(fuelType, year, licensePlate);
    }

    @GetMapping("/{id}")
    public CarResponse findById(@PathVariable Long id) {
        return carService.findById(id);
    }

    @PostMapping
    public ResponseEntity<CarResponse> create(@RequestBody CarRequest request) {
        CarResponse created = carService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarResponse> replace(@PathVariable Long id, @RequestBody CarRequest request) {
        return ResponseEntity.ok(carService.replace(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        carService.delete(id);
    }
}
