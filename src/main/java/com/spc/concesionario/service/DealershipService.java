package com.spc.concesionario.service;

import com.spc.concesionario.dto.BookSummaryResponse;
import com.spc.concesionario.dto.DealershipRequest;
import com.spc.concesionario.dto.DealershipResponse;
import com.spc.concesionario.dto.DealershipSummaryResponse;
import com.spc.concesionario.exception.DealershipNotFoundException;
import com.spc.concesionario.exception.MemberHasLoansException;
import com.spc.concesionario.mapper.DealershipMapper;
import com.spc.concesionario.model.Dealership;
import com.spc.concesionario.model.DealershipType;
import com.spc.concesionario.repository.DealerhipRepository;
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

    /*public List<BookSummaryResponse> loansOf(String id) {
        return loanService.loansOf(id).stream()   // loansOf lanza MemberNotFoundException si no existe
                .map(loanService::findBook)
                .map(bookMapper::toSummary)
                .toList();
    }*/

    public DealershipResponse create(DealershipRequest request) {
        Dealership saved = dealerhipRepository.save(
                dealershipMapper.toEntity(dealerhipRepository.nextId(), LocalDate.now(), request)
        );
        return dealershipMapper.toResponse(saved);
    }

    /*public void delete(String id) {
        getMember(id);
        int loans = loanService.loansOf(id).size();
        if (loans > 0) {
            throw new MemberHasLoansException(id, loans);
        }
        memberRepository.deleteById(id);
    }*/

    private Dealership getDealership(Long id) {
        return dealerhipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }
}
