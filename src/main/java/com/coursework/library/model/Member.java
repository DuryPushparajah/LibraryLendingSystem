package com.coursework.library.model;

public class Member {
    private Long id;
    private String name;
    private String email;
    private MemberTier membershipTier;

    public Member(Long id, String name, String email,
                  MemberTier membershipTier) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.membershipTier = membershipTier;
    }
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public MemberTier getMembershipTier() {
        return membershipTier;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMembershipTier(MemberTier membershipTier) {
        this.membershipTier = membershipTier;
    }
}
