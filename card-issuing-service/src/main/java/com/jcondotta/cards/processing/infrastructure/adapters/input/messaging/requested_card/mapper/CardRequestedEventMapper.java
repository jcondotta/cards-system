package com.jcondotta.cards.processing.infrastructure.adapters.input.messaging.requested_card.mapper;

import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.events.CardRequestedEvent;
import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.EventId;
import com.jcondotta.cards.domain.valueobjects.NameOnCard;
import com.jcondotta.cards.processing.infrastructure.adapters.input.messaging.CardRequestedMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
    componentModel = "spring",
    imports = {
        EventId.class,
        BankAccountId.class,
        AccountHolderId.class,
        NameOnCard.class,
        Currency.class
    }
)
public interface CardRequestedEventMapper {

    @Mapping(target = "eventId",        expression = "java(EventId.of(message.eventId()))")
    @Mapping(target = "bankAccountId", expression = "java(BankAccountId.of(message.bankAccountId()))")
    @Mapping(target = "accountHolderId",expression = "java(AccountHolderId.of(message.accountHolderId()))")
    @Mapping(target = "nameOnCard",    expression = "java(NameOnCard.of(message.nameOnCard()))")
    @Mapping(target = "currency",      expression = "java(Currency.valueOf(message.currency()))")
    @Mapping(target = "requestedAt",   source = "requestedAt")
    CardRequestedEvent toDomainEvent(CardRequestedMessage message);
}
