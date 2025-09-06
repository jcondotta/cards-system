package com.jcondotta.cards.processing.infrastructure.adapters.input.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcondotta.cards.application.ports.input.messaging.CardRequestedEventListener;
import com.jcondotta.cards.application.usecase.issue_card.IssueRequestedCardUseCase;
import com.jcondotta.cards.application.usecase.issue_card.mapper.IssueCardCommandMapper;
import com.jcondotta.cards.processing.infrastructure.adapters.input.messaging.requested_card.mapper.CardRequestedEventMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class SQSCardRequestedEventListener implements CardRequestedEventListener<Message<String>> {

    private final IssueRequestedCardUseCase useCase;
    private final CardRequestedEventMapper eventMapper;

    private final IssueCardCommandMapper commandMapper;
    private final ObjectMapper objectMapper;

    private Map<String, Object> cache = new HashMap<>();

    @Override
    @SqsListener(value = "${cloud.aws.sqs.queues.card-requested.queue-name}")
    public void consume(Message<String> envelope) {
        try {
            System.out.println(envelope);
            var requestedCardMessage = objectMapper.readValue(envelope.getPayload(), CardRequestedMessage.class);
            if(cache.containsKey(requestedCardMessage.eventId().toString())){
                log.info("Message with eventId={} already processed, skipping.", requestedCardMessage.eventId());
                return;
            }

            var requestedCardEvent = eventMapper.toDomainEvent(requestedCardMessage);
            useCase.execute(commandMapper.fromEvent(requestedCardEvent));

            cache.put(requestedCardMessage.eventId().toString(), requestedCardEvent);
        }
        catch (Exception e) {
            log.error("❌ Erro ao processar mensagem SQS FIFO", e);
            throw new RuntimeException("Erro no processamento da mensagem", e);
        }
    }
}
