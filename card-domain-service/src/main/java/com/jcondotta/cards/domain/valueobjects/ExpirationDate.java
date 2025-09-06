package com.jcondotta.cards.domain.valueobjects;

import java.time.LocalDateTime;


public record ExpirationDate(LocalDateTime value) {

    public static ExpirationDate of(LocalDateTime value) {
        return new ExpirationDate(value);
    }
}
