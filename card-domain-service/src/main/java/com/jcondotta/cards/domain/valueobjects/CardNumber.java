package com.jcondotta.cards.domain.valueobjects;

public record CardNumber(String value) {

    public static CardNumber of(String value) {
        return new CardNumber(value);
    }
}