package com.coursework.library.repository;

import com.coursework.library.model.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryMemberRepository implements MemberRepository {

    // In-memory storage for library members
    private final Map<Long, Member> members = new HashMap<>();

    // Save a new member or update an existing member
    @Override
    public Member save(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }

        if (member.getId() == null) {
            throw new IllegalArgumentException("Member ID cannot be null.");
        }

        members.put(member.getId(), member);

        return member;
    }

    // Retrieve all registered members
    @Override
    public List<Member> findAll() {

        return new ArrayList<>(members.values());
    }

    // Find a member using their ID
    @Override
    public Optional<Member> findById(Long id) {

        if (id == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(members.get(id));
    }

    // Delete a member using their ID
    @Override
    public void deleteById(Long id) {

        if (id == null) {
            return;
        }

        members.remove(id);
    }
}