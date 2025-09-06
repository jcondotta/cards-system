package com.jcondotta.cards.application.usecase.request_card.model;

import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.NameOnCard;

public record CardRequestCommand(BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency) {

    public static CardRequestCommand of(BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency) {
        return new CardRequestCommand(bankAccountId, accountHolderId, nameOnCard, currency);
    }
}