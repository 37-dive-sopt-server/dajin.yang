package org.sopt.service;

import org.sopt.controller.dto.MemberCreateReq;
import org.sopt.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberService {
    Long join(MemberCreateReq memberCreateReq);
    Optional<Member> findOne(Long memberId);
    List<Member> findAllMembers();
}
