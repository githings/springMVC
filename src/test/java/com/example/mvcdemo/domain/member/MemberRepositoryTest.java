package com.example.mvcdemo.domain.member;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemberRepositoryTest {

    private final MemberRepository memberRepository = MemberRepository.getInstance();

    @AfterEach
    void afterEach() {
        memberRepository.clear();
    }

    @Test
    void getInstance() {
    }

    @Test
    void save() {
        // given
        Member m = new Member("myName", 23);
        Member savedMember = memberRepository.save(m);

        // when
        Member findMember = memberRepository.findById(savedMember.getId());

        // then
        Assertions.assertThat(findMember).isEqualTo(savedMember);
    }

    @Test
    void findById() {
    }

    @Test
    void findAll() {
        // given
        Member m1 = new Member("myName1", 23);
        Member m2 = new Member("myName2", 24);
        Member m3 = new Member("myName3", 25);
        memberRepository.save(m1);
        memberRepository.save(m2);
        memberRepository.save(m3);

        // when
        List<Member> members = memberRepository.findAll();

        // then
        Assertions.assertThat(members.size()).isEqualTo(3);
        Assertions.assertThat(members).contains(m1, m2, m3);
    }

    @Test
    void deleteById() {
    }

    @Test
    void clear() {
    }
}