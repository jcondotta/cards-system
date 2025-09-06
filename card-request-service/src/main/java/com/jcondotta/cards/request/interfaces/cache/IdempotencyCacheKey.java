package com.jcondotta.cards.request.interfaces.cache;

import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;

public final class IdempotencyCacheKey {

    private static final String REQUESTED_CARD_TEMPLATE = "idempotencyKeys::request:%s";

    private IdempotencyCacheKey() {}

    public static String of(IdempotencyKey idempotencyKey) {
        return String.format(REQUESTED_CARD_TEMPLATE, idempotencyKey.value().toString());
    }
}