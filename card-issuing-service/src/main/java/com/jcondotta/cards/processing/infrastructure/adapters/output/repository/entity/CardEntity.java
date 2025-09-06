package com.jcondotta.cards.processing.infrastructure.adapters.output.repository.entity;

import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.enums.CardStatusEntity;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.enums.CurrencyEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "cards")
public class CardEntity {

    @Id
    @Column(name = "card_id")
    private UUID cardId;

    @Column(name = "bank_account_id")
    private UUID bankAccountId;

    @Column(name = "account_holder_id")
    private UUID accountHolderId;

    @Column(name = "name_on_card", length = 26)
    private String nameOnCard;

    @Column(name = "expiration_date", nullable = false)
    private LocalDateTime expirationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 15)
    private CardStatusEntity status;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency", nullable = false, length = 3)
    private CurrencyEntity currency;

    @Column(name = "daily_withdrawal_limit", nullable = false)
    private int dailyWithdrawalLimit;

    @Column(name = "daily_payment_limit", nullable = false)
    private int dailyPaymentLimit;

    @Embedded
    private CreatedAtEmbeddable createdAt;
}
