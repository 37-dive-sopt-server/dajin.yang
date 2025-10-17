package org.sopt.service;

import org.sopt.controller.dto.MemberCreateReq;
import org.sopt.domain.Member;
import org.sopt.exception.DuplicateEmailException;
import org.sopt.repository.MemberRepository;

import java.util.List;
import java.util.Optional;

public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }


    @Override
    public Long join(MemberCreateReq memberCreateReq) {
        if (memberRepository.existsByEmail(memberCreateReq.email())) {
            throw new DuplicateEmailException("❌ 회원 등록 실패(이메일 중복)");
        }

        Member member=new Member(
                memberCreateReq.name(),
                memberCreateReq.email(),
                memberCreateReq.birthDate(),
                memberCreateReq.gender()
        );

        Member saved = memberRepository.save(member);

        return saved.getId();
    }

    @Override
    public Optional<Member> findOne(Long memberId) {
        return memberRepository.findById(memberId);
    }

    @Override
    public List<Member> findAllMembers() {
        return memberRepository.findAll();
    }
}