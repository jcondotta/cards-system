package com.jcondotta.cards.application.usecase.shared.model;

import java.time.Instant;

public record IdempotencyRecord(String idempotencyKey, String requestHash, Instant createdAt) {}
