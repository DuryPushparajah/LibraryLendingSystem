
package com.coursework.library.service;

import com.coursework.library.model.Member;
import com.coursework.library.repository.MemberRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member createMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }

        if (member.getName() == null || member.getName().isBlank()) {
            throw new IllegalArgumentException("Member name is required.");
        }

        if (member.getEmail() == null || member.getEmail().isBlank()) {
            throw new IllegalArgumentException("Member email is required.");
        }

        // Generate a new member ID
        Long newId = memberRepository.findAll()
                .stream()
                .mapToLong(existingMember -> existingMember.getId())
                .max()
                .orElse(0L) + 1;

        member.setId(newId);

        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMemberById(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("Member ID cannot be null.");
        }

        return memberRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Member not found with ID: " + id));
    }

    public Member updateMember(Long id, Member updatedMember) {

        if (id == null) {
            throw new IllegalArgumentException("Member ID cannot be null.");
        }

        if (updatedMember == null) {
            throw new IllegalArgumentException("Updated member cannot be null.");
        }

        Member existingMember = getMemberById(id);

        if (updatedMember.getName() == null
                || updatedMember.getName().isBlank()) {
            throw new IllegalArgumentException("Member name is required.");
        }

        if (updatedMember.getEmail() == null
                || updatedMember.getEmail().isBlank()) {
            throw new IllegalArgumentException("Member email is required.");
        }

        existingMember.setName(updatedMember.getName());
        existingMember.setEmail(updatedMember.getEmail());
        existingMember.setMembershipTier(
                updatedMember.getMembershipTier());

        return memberRepository.save(existingMember);
    }

    public void deleteMember(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("Member ID cannot be null.");
        }

        getMemberById(id);

        memberRepository.deleteById(id);
    }
}
