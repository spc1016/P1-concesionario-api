package com.joyfe.concesionario.mapper;

import com.joyfe.concesionario.dto.DealershipRequest;
import com.joyfe.concesionario.dto.DealershipResponse;
import com.joyfe.concesionario.dto.DealershipSummaryResponse;
import com.spc.concesionario.dto.*;
import com.joyfe.concesionario.model.Dealership;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DealershipMapper {

    // El id y openingDate no viene en la petición: lo recibe aparte
    public Dealership toEntity(Long id, LocalDate openingDate, DealershipRequest request) {
        return new Dealership(
                id,
                request.name(),
                request.city(),
                request.address(),
                request.phone(),
                request.capacity(),
                request.type(),
                openingDate,
                request.hasWorkshop()
        );
    }

    public DealershipResponse toResponse(Dealership dealership) {
        return new DealershipResponse(
                dealership.id(),
                dealership.name(),
                dealership.city(),
                dealership.address(),
                dealership.phone(),
                dealership.capacity(),
                dealership.type(),
                dealership.openingDate(),
                dealership.hasWorkshop()
        );
    }

    public DealershipSummaryResponse toSummary(Dealership dealership) {
        return new DealershipSummaryResponse(
                dealership.id(),
                dealership.name(),
                dealership.city(),
                dealership.phone(),
                dealership.type()
        );
    }
}
