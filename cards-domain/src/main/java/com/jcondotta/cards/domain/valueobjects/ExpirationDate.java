package com.jcondotta.cards.domain.valueobjects;

import java.time.Clock;
import java.time.LocalDate;

public record ExpirationDate(LocalDate value) {

    private static final Clock SYSTEM_UTC_CLOCK = Clock.systemUTC();

    public ExpirationDate {
//        Objects.requireNonNull(value, AccountHolder.DATE_OF_BIRTH_NOT_NULL);
//
//        if (value.isAfter(LocalDate.now(SYSTEM_UTC_CLOCK))) {
//            throw new IllegalArgumentException(AccountHolder.DATE_OF_BIRTH_NOT_IN_PAST);
//        }
    }

    public static ExpirationDate of(LocalDate value) {
        return new ExpirationDate(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
