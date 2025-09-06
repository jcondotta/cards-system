package com.jcondotta.cards.application.usecase.shared.exceptions;

import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;

public final class IdempotencyKeyConflictException extends RuntimeException {

    public IdempotencyKeyConflictException(IdempotencyKey idempotencyKey) {
        super("Idempotency key: " + idempotencyKey.value() + " was reused with a different payload.");
    }

}