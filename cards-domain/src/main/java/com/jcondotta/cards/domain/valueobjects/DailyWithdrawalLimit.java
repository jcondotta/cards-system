package com.jcondotta.cards.domain.valueobjects;

public record DailyWithdrawalLimit(int amount) {
    public DailyWithdrawalLimit {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
    }
}