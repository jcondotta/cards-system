package com.jcondotta.cards.domain.valueobjects;

public record DailyPaymentLimit(int amount) {
    public DailyPaymentLimit {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be non negative value");
        }
    }

    public static DailyPaymentLimit of(int amount) {
        return new DailyPaymentLimit(amount);
    }
}