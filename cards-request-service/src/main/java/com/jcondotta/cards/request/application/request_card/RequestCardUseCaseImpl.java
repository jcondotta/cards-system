package com.jcondotta.cards.request.application.request_card;

import com.jcondotta.cards.application.ports.output.messaging.CardRequestedMessageProducer;
import com.jcondotta.cards.application.usecase.request_card.RequestCardUseCase;
import com.jcondotta.cards.application.usecase.request_card.mapper.RequestCardCommandMapper;
import com.jcondotta.cards.application.usecase.request_card.model.RequestCardCommand;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Clock;

@Slf4j
@Service
@AllArgsConstructor
public class RequestCardUseCaseImpl implements RequestCardUseCase {

    private final RequestCardCommandMapper commandMapper;
    private final CardRequestedMessageProducer messageProducer;
    private final Clock clock;

    @Override
    public void execute(RequestCardCommand command, IdempotencyKey idempotencyKey) {
        log.info("Executing request card use case with idempotency key: {}", idempotencyKey.value());

        var cardRequestedEvent = commandMapper.toEvent(command, idempotencyKey, clock);
        messageProducer.send(cardRequestedEvent);
    }
}
