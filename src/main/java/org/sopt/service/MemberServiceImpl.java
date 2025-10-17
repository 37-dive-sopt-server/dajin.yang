package org.sopt.service;

import org.sopt.domain.Member;
import org.sopt.repository.MemberRepository;
import org.sopt.repository.MemoryMemberRepository;

import java.util.List;
import java.util.Optional;

public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }


    @Override
    public Long join(String name, String email) {
        if (email != null && !email.isBlank() && memberRepository.existsByEmail(email)) {
            return null;
        }

        Member saved = memberRepository.save(new Member(null, name, email, null, null));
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