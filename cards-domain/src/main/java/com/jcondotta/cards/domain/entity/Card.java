package com.jcondotta.cards.domain.entity;

import com.jcondotta.cards.domain.enums.CardStatus;
import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.*;

import java.time.ZonedDateTime;

public class Card {

    private final CardId cardId;
    private final BankAccountId bankAccountId;
    private final CardholderName cardholderName;
    private final CardNumber cardNumber;
    private final ExpirationDate expirationDate;
    private final CardStatus cardStatus;
    private final Currency currency;
    private final ZonedDateTime createdAt;
    private DailyWithdrawalLimit dailyWithdrawalLimit;
    private DailyPaymentLimit dailyPaymentLimit;

    public Card(
        CardId cardId,
        BankAccountId bankAccountId,
        CardholderName cardholderName,
        CardNumber cardNumber,
        ExpirationDate expirationDate,
        CardStatus cardStatus,
        Currency currency,
        ZonedDateTime createdAt,
        DailyWithdrawalLimit dailyWithdrawalLimit,
        DailyPaymentLimit dailyPaymentLimit) {
        this.cardId = cardId;
        this.bankAccountId = bankAccountId;
        this.cardholderName = cardholderName;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.cardStatus = cardStatus;
        this.currency = currency;
        this.createdAt = createdAt;
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
        this.dailyPaymentLimit = dailyPaymentLimit;
    }

    public CardId getCardId() {
        return cardId;
    }

    public BankAccountId getBankAccountId() {
        return bankAccountId;
    }

    public CardholderName getCardholderName() {
        return cardholderName;
    }

    public CardNumber getCardNumber() {
        return cardNumber;
    }

    public ExpirationDate getExpirationDate() {
        return expirationDate;
    }

    public CardStatus getCardStatus() {
        return cardStatus;
    }

    public Currency getCurrency() {
        return currency;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public DailyWithdrawalLimit getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(DailyWithdrawalLimit dailyWithdrawalLimit) {
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    public DailyPaymentLimit getDailyPaymentLimit() {
        return dailyPaymentLimit;
    }

    public void setDailyPaymentLimit(DailyPaymentLimit dailyPaymentLimit) {
        this.dailyPaymentLimit = dailyPaymentLimit;
    }

    public static Card of(
        CardId cardId,
        BankAccountId bankAccountId,
        CardholderName cardholderName,
        CardNumber cardNumber,
        ExpirationDate expirationDate,
        CardStatus cardStatus,
        Currency currency,
        ZonedDateTime createdAt,
        DailyWithdrawalLimit dailyWithdrawalLimit,
        DailyPaymentLimit dailyPaymentLimit) {
        return new Card(cardId, bankAccountId, cardholderName, cardNumber, expirationDate, cardStatus, currency, createdAt, dailyWithdrawalLimit, dailyPaymentLimit);
    }
}
