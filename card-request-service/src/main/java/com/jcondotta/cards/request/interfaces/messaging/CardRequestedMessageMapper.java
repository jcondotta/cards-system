package com.jcondotta.cards.request.interfaces.messaging;

import com.jcondotta.cards.domain.events.CardRequestedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {
    com.jcondotta.cards.domain.valueobjects.BankAccountId.class,
    com.jcondotta.cards.domain.valueobjects.AccountHolderId.class,
    com.jcondotta.cards.domain.valueobjects.NameOnCard.class
})
public interface CardRequestedMessageMapper {

    @Mapping(target = "eventId", expression = "java(event.eventId().value())")
    @Mapping(target = "bankAccountId", expression = "java(event.bankAccountId().value())")
    @Mapping(target = "accountHolderId", expression = "java(event.accountHolderId().value())")
    @Mapping(target = "nameOnCard", expression = "java(event.nameOnCard().value())")
    @Mapping(target = "currency", expression = "java(event.currency().name())")
    @Mapping(target = "requestedAt", source = "requestedAt")
    CardRequestedMessage toMessage(CardRequestedEvent event);
}
