package com.jcondotta.cards.domain.valueobjects;

import java.util.Locale;

public record NameOnCard(String value) {

    public static final int MAX_LENGTH = 26;

    public NameOnCard {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Name on card cannot be blank");
        }
        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Name on card must not exceed " + MAX_LENGTH + " characters");
        }
        value = value.toUpperCase(Locale.ROOT);
    }

    public static NameOnCard of(String value) {
        return new NameOnCard(value);
    }

    @Override
    public String toString() {
        return value;
    }
}