package com.jcondotta.cards.processing.infrastructure.adapters.input.messaging;

import java.time.ZonedDateTime;
import java.util.UUID;

public record CardRequestedMessage(UUID eventId, UUID bankAccountId, UUID accountHolderId, String nameOnCard, String currency, ZonedDateTime requestedAt) {}