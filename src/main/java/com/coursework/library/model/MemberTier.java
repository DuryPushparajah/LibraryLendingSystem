package com.coursework.library.model;

public enum MemberTier {

    BASIC(2),
    STANDARD(5),
    PREMIUM(10);

    private final int maximumActiveLoans;

    MemberTier(int maximumActiveLoans) {
        this.maximumActiveLoans = maximumActiveLoans;
    }

    public int getMaximumActiveLoans() {
        return maximumActiveLoans;
    }
}
