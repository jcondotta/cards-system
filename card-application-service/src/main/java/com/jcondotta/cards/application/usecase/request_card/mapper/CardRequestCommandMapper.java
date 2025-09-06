package com.jcondotta.cards.application.usecase.request_card.mapper;

import com.jcondotta.cards.application.usecase.request_card.model.CardRequestCommand;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;
import com.jcondotta.cards.domain.events.CardRequestedEvent;
import com.jcondotta.cards.domain.valueobjects.EventId;
import org.mapstruct.Mapper;

import java.time.Clock;
import java.time.ZonedDateTime;

@Mapper(componentModel = "spring")
public interface CardRequestCommandMapper {

    default CardRequestedEvent toEvent(CardRequestCommand command, IdempotencyKey idempotencyKey, Clock clock) {
        return CardRequestedEvent.of(
            EventId.of(idempotencyKey.value()),
            command.bankAccountId(),
            command.accountHolderId(),
            command.nameOnCard(),
            command.currency(),
            ZonedDateTime.now(clock)
        );
    }
}
