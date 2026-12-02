package com.joyfe.concesionario.service;

import com.joyfe.concesionario.dto.DealershipRequest;
import com.joyfe.concesionario.dto.DealershipResponse;
import com.joyfe.concesionario.dto.DealershipSummaryResponse;
import com.joyfe.concesionario.exception.DealershipAlreadyExistsException;
import com.joyfe.concesionario.exception.DealershipNotFoundException;
import com.joyfe.concesionario.mapper.DealershipMapper;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.DealershipType;
import com.joyfe.concesionario.repository.DealerhipRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DealershipService {

    private final DealerhipRepository dealerhipRepository;
    //private final LoanService loanService;   // un servicio puede usar otro servicio
    private final DealershipMapper dealershipMapper;
    //private final BookMapper bookMapper;

    public DealershipService(DealerhipRepository dealerhipRepository, DealershipMapper dealershipMapper) {
        this.dealerhipRepository = dealerhipRepository;
        //this.loanService = loanService;
        this.dealershipMapper = dealershipMapper;
        //this.bookMapper = bookMapper;
    }

    public List<DealershipSummaryResponse> findAll(DealershipType type) {
        return dealerhipRepository.findAll().stream()
                .filter(dealership -> type == null || dealership.type() == type)
                .map(dealershipMapper::toSummary)
                .toList();
    }

    public DealershipResponse findById(Long id) {
        return dealershipMapper.toResponse(getDealership(id));
    }

    public DealershipResponse create(DealershipRequest request) {
        dealershipExists(request.name(), null);

        Dealership saved = dealerhipRepository.save(
                dealershipMapper.toEntity(dealerhipRepository.nextId(), LocalDate.now(), request)
        );
        return dealershipMapper.toResponse(saved);
    }

    public DealershipResponse replace(Long id, DealershipRequest request){
        Dealership existing = getDealership(id);
        dealershipExists(request.name(), id);

        Dealership updated = dealershipMapper.toEntity(id, existing.openingDate(), request);
        return dealershipMapper.toResponse(dealerhipRepository.save(updated));

    }

    public void delete(Long id) {
        getDealership(id);
        // TODO: Caundo implemente Cars comrpobar si el concesionario tiene para lanzar 409
        dealerhipRepository.deleteById(id);
    }

    private Dealership getDealership(Long id) {
        return dealerhipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }

    private void dealershipExists(String name, Long excludeId){
        String normalizedName = name.strip();
        boolean exists = dealerhipRepository.findAll().stream()
                .filter(d -> !d.id().equals(excludeId))
                .anyMatch(dealership -> dealership.name().equalsIgnoreCase(normalizedName));
        if(exists){
            throw new DealershipAlreadyExistsException(normalizedName);
        }
    }
}
