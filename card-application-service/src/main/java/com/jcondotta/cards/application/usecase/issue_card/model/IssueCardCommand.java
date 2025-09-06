package com.jcondotta.cards.application.usecase.issue_card.model;

import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.NameOnCard;

import java.time.ZonedDateTime;

public record IssueCardCommand(BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency, ZonedDateTime requestedAt) {

    public static IssueCardCommand of(BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency, ZonedDateTime requestedAt) {
        return new IssueCardCommand(bankAccountId, accountHolderId, nameOnCard, currency, requestedAt);
    }
}