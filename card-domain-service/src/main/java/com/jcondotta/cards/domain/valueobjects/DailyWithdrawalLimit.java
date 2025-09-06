package com.jcondotta.cards.domain.valueobjects;

public record DailyWithdrawalLimit(int amount) {
    public DailyWithdrawalLimit {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be non-negative value");
        }
    }

    public static DailyWithdrawalLimit of(int amount) {
        return new DailyWithdrawalLimit(amount);
    }
}