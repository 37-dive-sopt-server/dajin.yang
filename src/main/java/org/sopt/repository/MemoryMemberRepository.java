package org.sopt.repository;

import org.sopt.domain.Member;
import org.sopt.exception.DuplicateEmailException;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class MemoryMemberRepository implements MemberRepository {

    private final Map<Long, Member> store = new HashMap<>();
    private final Map<String, Long> emailIndex = new HashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    @Override
    public Member save(Member member) {
        final String emailKey = normalize(member.getEmail());

        synchronized (this) {
            if (!emailKey.isEmpty()) {
                Long existing = emailIndex.get(emailKey);
                if (existing != null && !existing.equals(member.getId())) {
                    throw new DuplicateEmailException("❌ 회원 등록 실패(이메일 중복)");
                }
            }

            Long id = (member.getId() != null) ? member.getId() : seq.incrementAndGet();

            Member toSave = new Member(
                    id,
                    member.getName(),
                    member.getEmail(),
                    member.getBirthDate(),
                    member.getGender()
            );

            store.put(id, toSave);
            if (!emailKey.isEmpty()) {
                emailIndex.put(emailKey, id);
            }
            return toSave;
        }
    }

    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Member> findByEmail(String email) {
        String emailKey = normalize(email);
        Long id = emailIndex.get(emailKey);
        if (id == null) return Optional.empty();
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByEmail(String email) {
        return emailIndex.containsKey(normalize(email));
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public synchronized void deleteById(Long id) {
        Member removed = store.remove(id);
        if (removed != null && removed.getEmail() != null) {
            emailIndex.remove(normalize(removed.getEmail()));
        }
    }

    private static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }
}