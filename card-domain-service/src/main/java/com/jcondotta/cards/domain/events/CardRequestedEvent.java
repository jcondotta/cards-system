package com.jcondotta.cards.domain.events;

import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.NameOnCard;
import com.jcondotta.cards.domain.valueobjects.EventId;

import java.time.ZonedDateTime;

public record CardRequestedEvent(
    EventId eventId,
    BankAccountId bankAccountId,
    AccountHolderId accountHolderId,
    NameOnCard nameOnCard,
    Currency currency,
    ZonedDateTime requestedAt) {

    public static CardRequestedEvent of(EventId eventId, BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency, ZonedDateTime requestedAt) {
        return new CardRequestedEvent(eventId, bankAccountId, accountHolderId, nameOnCard, currency, requestedAt);
    }
}