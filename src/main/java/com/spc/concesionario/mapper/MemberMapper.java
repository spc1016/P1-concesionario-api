package com.spc.concesionario.mapper;

import com.spc.concesionario.dto.MemberRequest;
import com.spc.concesionario.dto.MemberResponse;
import com.spc.concesionario.dto.MemberSummaryResponse;
import com.spc.concesionario.model.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    // El id no viene en la petición: lo recibe aparte
    public Member toEntity(String id, MemberRequest request) {
        return new Member(id, request.name(), request.email(), request.type());
    }

    public MemberResponse toResponse(Member member) {
        return new MemberResponse(member.id(), member.name(), member.email(), member.type());
    }

    public MemberSummaryResponse toSummary(Member member) {
        return new MemberSummaryResponse(member.id(), member.name());
    }
}
