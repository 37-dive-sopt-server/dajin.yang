package org.sopt.controller;

import org.sopt.controller.dto.MemberCreateReq;
import org.sopt.domain.Member;
import org.sopt.service.MemberService;

import java.util.List;
import java.util.Optional;


public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    public Long createMember(MemberCreateReq memberCreateReq) {
        return memberService.join(memberCreateReq);
    }

    public Optional<Member> findMemberById(Long id) {
        return memberService.findOne(id);
    }

    public List<Member> getAllMembers() {
        return memberService.findAllMembers();
    }
}