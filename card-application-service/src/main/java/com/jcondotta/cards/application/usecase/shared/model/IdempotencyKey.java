package com.jcondotta.cards.application.usecase.shared.model;

import java.util.Objects;
import java.util.UUID;

public record IdempotencyKey(UUID value) {
    public IdempotencyKey {
        Objects.requireNonNull(value, "IdempotencyKey value must not be null");
    }

    public static IdempotencyKey of(UUID uuid) {
        return new IdempotencyKey(uuid);
    }
}
