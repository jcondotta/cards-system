package com.jcondotta.cards.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record AccountHolderId(UUID value) {

    public static final String ID_NOT_NULL_MESSAGE = "account holder id value must not be null.";

    public AccountHolderId {
        Objects.requireNonNull(value, ID_NOT_NULL_MESSAGE);
    }

    public static AccountHolderId of(UUID value) {
        return new AccountHolderId(value);
    }
}