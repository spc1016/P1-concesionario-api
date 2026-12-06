package com.joyfe.concesionario.controller;

import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.dto.DealershipRequest;
import com.joyfe.concesionario.dto.DealershipResponse;
import com.joyfe.concesionario.dto.DealershipStatsResponse;
import com.joyfe.concesionario.dto.DealershipSummaryResponse;
import com.joyfe.concesionario.model.DealershipType;
import com.joyfe.concesionario.service.DealershipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/dealerships")
public class DealershipController {

    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping
    public List<DealershipSummaryResponse> findAll(@RequestParam(required = false) DealershipType type) {
        return dealershipService.findAll(type);
    }

    @GetMapping("/{id}")
    public DealershipResponse findById(@PathVariable Long id) {
        return dealershipService.findById(id);
    }

    @GetMapping("/{id}/cars")
    public List<CarSummaryResponse> cars(@PathVariable Long id) {
        return dealershipService.carsOf(id);
    }

    @GetMapping("/{id}/stats")
    public DealershipStatsResponse stats(@PathVariable Long id) {
        return dealershipService.getStats(id);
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
    }
}
