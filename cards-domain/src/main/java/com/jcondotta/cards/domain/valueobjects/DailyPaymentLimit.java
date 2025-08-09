package com.jcondotta.cards.domain.valueobjects;

public record DailyPaymentLimit(int amount) {
    public DailyPaymentLimit {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
    }
}