package com.spc.concesionario.service;

import com.spc.concesionario.dto.BookSummaryResponse;
import com.spc.concesionario.dto.MemberRequest;
import com.spc.concesionario.dto.MemberResponse;
import com.spc.concesionario.dto.MemberSummaryResponse;
import com.spc.concesionario.exception.MemberHasLoansException;
import com.spc.concesionario.exception.MemberNotFoundException;
import com.spc.concesionario.mapper.BookMapper;
import com.spc.concesionario.mapper.MemberMapper;
import com.spc.concesionario.model.Member;
import com.spc.concesionario.model.MembershipType;
import com.spc.concesionario.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final LoanService loanService;   // un servicio puede usar otro servicio
    private final MemberMapper memberMapper;
    private final BookMapper bookMapper;

    public MemberService(MemberRepository memberRepository, LoanService loanService,
                         MemberMapper memberMapper, BookMapper bookMapper) {
        this.memberRepository = memberRepository;
        this.loanService = loanService;
        this.memberMapper = memberMapper;
        this.bookMapper = bookMapper;
    }

    public List<MemberSummaryResponse> findAll(MembershipType type) {
        return memberRepository.findAll().stream()
                .filter(member -> type == null || member.type() == type)
                .map(memberMapper::toSummary)
                .toList();
    }

    public MemberResponse findById(String id) {
        return memberMapper.toResponse(getMember(id));
    }

    public List<BookSummaryResponse> loansOf(String id) {
        return loanService.loansOf(id).stream()   // loansOf lanza MemberNotFoundException si no existe
                .map(loanService::findBook)
                .map(bookMapper::toSummary)
                .toList();
    }

    public MemberResponse create(MemberRequest request) {
        Member saved = memberRepository.save(memberMapper.toEntity(memberRepository.nextId(), request));
        return memberMapper.toResponse(saved);
    }

    public void delete(String id) {
        getMember(id);
        int loans = loanService.loansOf(id).size();
        if (loans > 0) {
            throw new MemberHasLoansException(id, loans);
        }
        memberRepository.deleteById(id);
    }

    private Member getMember(String id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }
}
