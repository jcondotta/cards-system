package com.jcondotta.cards.domain.events;

import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.CardId;
import com.jcondotta.cards.domain.valueobjects.EventId;

import java.time.ZonedDateTime;

public record CardIssuedEvent(
    EventId eventId,
    CardId cardId,
    BankAccountId bankAccountId,
    AccountHolderId accountHolderId,
    ZonedDateTime requestedAt) {

    public static CardIssuedEvent of(EventId eventId, CardId cardId, BankAccountId bankAccountId, AccountHolderId accountHolderId, ZonedDateTime requestedAt) {
        return new CardIssuedEvent(eventId, cardId, bankAccountId, accountHolderId, requestedAt);
    }
}