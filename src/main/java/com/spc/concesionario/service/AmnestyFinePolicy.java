package com.spc.concesionario.service;

import com.spc.concesionario.model.MembershipType;
import org.springframework.stereotype.Component;

// Semana de amnistía: no hay multas. Nombre de bean explícito.
@Component("amnestyFinePolicy")
public class AmnestyFinePolicy implements FinePolicy {

    @Override
    public int fineCents(MembershipType type, long daysLate) {
        return 0;
    }
}
