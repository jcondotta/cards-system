package com.jcondotta.cards.domain.entity;

import com.jcondotta.cards.domain.enums.CardStatus;
import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.*;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.UUID;

public class Card {

    private final CardId cardId;
    private final BankAccountId bankAccountId;
    private final AccountHolderId accountHolderId;
    private final NameOnCard nameOnCard;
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
        AccountHolderId accountHolderId,
        NameOnCard nameOnCard,
        CardNumber cardNumber,
        ExpirationDate expirationDate,
        CardStatus cardStatus,
        Currency currency,
        ZonedDateTime createdAt,
        DailyWithdrawalLimit dailyWithdrawalLimit,
        DailyPaymentLimit dailyPaymentLimit) {
        this.cardId = cardId;
        this.bankAccountId = bankAccountId;
        this.accountHolderId = accountHolderId;
        this.nameOnCard = nameOnCard;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.cardStatus = cardStatus;
        this.currency = currency;
        this.createdAt = createdAt;
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
        this.dailyPaymentLimit = dailyPaymentLimit;
    }

    public static Card issueCard(BankAccountId bankAccountId, AccountHolderId accountHolderId, NameOnCard nameOnCard, Currency currency, Clock clock) {
//        var cardId = CardId.newId();
//        var cardNumber = CardNumber.generateRandom();
//        var expirationDate = ExpirationDate.fromNowPlusYears(3, clock);
//        var cardStatus = CardStatus.ACTIVE;
//        var createdAt = ZonedDateTime.now(clock);
//        var dailyWithdrawalLimit = DailyWithdrawalLimit.defaultLimit();
//        var dailyPaymentLimit = DailyPaymentLimit.defaultLimit();

        return new Card(CardId.of(UUID.randomUUID()), bankAccountId, accountHolderId, nameOnCard, CardNumber.of("1234"),
            ExpirationDate.of(LocalDateTime.now(clock).plusYears(5)), CardStatus.ISSUED, currency,
            ZonedDateTime.now(clock), DailyWithdrawalLimit.of(600), DailyPaymentLimit.of(2000));
    }

    public CardId getCardId() {
        return cardId;
    }

    public BankAccountId getBankAccountId() {
        return bankAccountId;
    }

    public AccountHolderId getAccountHolderId() {
        return accountHolderId;
    }

    public NameOnCard getNameOnCard() {
        return nameOnCard;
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
        AccountHolderId accountHolderId,
        NameOnCard nameOnCard,
        CardNumber cardNumber,
        ExpirationDate expirationDate,
        CardStatus cardStatus,
        Currency currency,
        ZonedDateTime createdAt,
        DailyWithdrawalLimit dailyWithdrawalLimit,
        DailyPaymentLimit dailyPaymentLimit) {
        return new Card(cardId, bankAccountId, accountHolderId, nameOnCard, cardNumber, expirationDate, cardStatus, currency, createdAt, dailyWithdrawalLimit, dailyPaymentLimit);
    }
}
