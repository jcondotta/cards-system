package com.jcondotta.cards.request.interfaces.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcondotta.cards.application.ports.output.messaging.CardRequestedEventProducer;
import com.jcondotta.cards.domain.events.CardRequestedEvent;
import com.jcondotta.cards.request.infrastructure.properties.QueueProperties;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SQSCardRequestedEventProducer implements CardRequestedEventProducer {

    private final SqsTemplate sqsTemplate;
    private final CardRequestedMessageMapper messageMapper;
    private final ObjectMapper objectMapper;

    private final QueueProperties queueProperties;

    @Override
    public void send(CardRequestedEvent event) {
        try {
            var messageBody = objectMapper.writeValueAsString(messageMapper.toMessage(event));
            var cardRequestedQueueName = queueProperties.cardRequested().queueName();

            var sendMessageFuture = sqsTemplate.sendAsync(to -> to
                .queue(cardRequestedQueueName)
                .payload(messageBody)
                .messageGroupId(DigestUtils.sha256Hex(event.bankAccountId().value().toString()))
                .messageDeduplicationId(event.eventId().value().toString())
            );

            sendMessageFuture.thenAccept(response -> {
                    log.info("✅ SQS message sent successfully. messageId={}, sequenceNumber={}, queue={}",
                        response.messageId(),
                        response.message(),
                        cardRequestedQueueName
                    );
                })
                .exceptionally(exception -> {
                    log.error("❌ Failed to send SQS message to queue={} | cause={}",
                        cardRequestedQueueName,
                        exception.getMessage(),
                        exception
                    );
                    return null;
                });
        }
        catch (JsonProcessingException e) {
            log.error("Failed to serialize RequestedCardEvent [eventId={}]: {}", event.eventId(), e.getMessage(), e);
        }
    }
}