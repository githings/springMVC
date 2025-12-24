package com.example.mvcdemo.domain.member;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

public class MemberRepository {

    private static final ConcurrentMap<Long, Member> store = new ConcurrentHashMap<>();
    private static final AtomicLong sequence = new AtomicLong(0L);
    private static final MemberRepository instance = new MemberRepository();

    private MemberRepository() {}
    public static MemberRepository getInstance() { return instance; }

    public Member save(Member member) {
        member.setId(sequence.incrementAndGet());
        store.put(member.getId(), member);
        return member;
    }

    public Member findById(Long id) { return store.get(id); }

    public List<Member> findAll() { return new ArrayList<>(store.values()); }

    public void deleteById(Long id) { store.remove(id); }

    public void clear() { store.clear(); }
}
