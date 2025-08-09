package com.jcondotta.cards.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record CardId(UUID value) {

    public static final String ID_NOT_NULL_MESSAGE = "card id value must not be null.";

    public CardId {
        Objects.requireNonNull(value, ID_NOT_NULL_MESSAGE);
    }

    public static CardId of(UUID value) {
        return new CardId(value);
    }

    public static CardId newId() {
        return new CardId(UUID.randomUUID());
    }

    public String toString() {
        return value.toString();
    }
}