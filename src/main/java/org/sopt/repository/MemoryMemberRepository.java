package org.sopt.repository;

import org.sopt.domain.Member;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class MemoryMemberRepository implements MemberRepository {

    private final Map<Long, Member> store = new HashMap<>();
    private final Map<String, Long> emailIndex = new HashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    @Override
    public synchronized Member save(Member member) {
        Long id = member.getId() != null ? member.getId() : seq.incrementAndGet();

        if (member.getId() != null) {
            Member old = store.get(member.getId());
            if (old != null && old.getEmail() != null) {
                emailIndex.remove(normalize(old.getEmail()));
            }
        }

        Member toSave = new Member(
                id,
                member.getName(),
                member.getEmail(),
                member.getBirthDate(),
                member.getGender()
        );

        store.put(id, toSave);
        if (toSave.getEmail() != null && !toSave.getEmail().isBlank()) {
            emailIndex.put(normalize(toSave.getEmail()), id);
        }
        return toSave;
    }

    @Override
    public synchronized Optional<Member> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized Optional<Member> findByEmail(String email) {
        String key = normalize(email);
        Long id = emailIndex.get(key);
        if (id == null) return Optional.empty();
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized boolean existsByEmail(String email) {
        return emailIndex.containsKey(normalize(email));
    }

    @Override
    public synchronized List<Member> findAll() {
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