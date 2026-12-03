package com.joyfe.concesionario.controller;

import com.joyfe.concesionario.dto.*;
import com.joyfe.concesionario.model.DealershipType;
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
@RequestMapping("/api/v1/books")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    /*@GetMapping
    public List<DealershipSummaryResponse> findAll(@RequestParam(required = false) DealershipType type) {
        return dealershipService.findAll(type);
    }

    @GetMapping("/{id}")
    public DealershipResponse findById(@PathVariable Long id) {
        return dealershipService.findById(id);
    }
    @PostMapping
    public ResponseEntity<DealershipResponse> create(@RequestBody DealershipRequest request){
        DealershipResponse created = dealershipService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DealershipResponse> replace(@PathVariable Long id, @RequestBody DealershipRequest request){
        return ResponseEntity.ok(dealershipService.replace(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dealershipService.delete(id);
    }*/
}
