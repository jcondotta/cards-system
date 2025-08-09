package com.jcondotta.cards.domain.events;

import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.CardholderName;
import com.jcondotta.cards.domain.valueobjects.EventId;

import java.time.ZonedDateTime;

public record CardRequestedEvent(
    EventId eventId,
    BankAccountId bankAccountId,
    CardholderName cardholderName,
    ZonedDateTime requestedAt) {

    public static CardRequestedEvent of(EventId eventId, BankAccountId bankAccountId, CardholderName cardholderName, ZonedDateTime requestedAt) {
        return new CardRequestedEvent(eventId, bankAccountId, cardholderName, requestedAt);
    }
}