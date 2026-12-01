package com.spc.concesionario.dto;

import com.spc.concesionario.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
