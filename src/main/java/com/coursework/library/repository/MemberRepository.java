package com.coursework.library.repository;

import com.coursework.library.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    Member save(Member member);

    List<Member> findAll();

    Optional<Member> findById(Long id);

    void deleteById(Long id);
}