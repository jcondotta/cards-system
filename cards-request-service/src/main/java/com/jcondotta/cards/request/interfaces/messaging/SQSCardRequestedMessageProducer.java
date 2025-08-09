package com.jcondotta.cards.request.interfaces.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcondotta.cards.application.ports.output.messaging.CardRequestedMessageProducer;
import com.jcondotta.cards.domain.events.CardRequestedEvent;
import com.jcondotta.cards.request.infrastructure.properties.CardsRequestedQueueProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Slf4j
@Component
@RequiredArgsConstructor
public class SQSCardRequestedMessageProducer implements CardRequestedMessageProducer {

    private final SqsAsyncClient sqsAsyncClient;
    private final ObjectMapper objectMapper;

    private final CardsRequestedQueueProperties cardsRequestedQueueProperties;

    @Override
    public void send(CardRequestedEvent event) {
        var sendMessageRequest = SendMessageRequest.builder()
            .queueUrl(cardsRequestedQueueProperties.queueUrl())
            .messageBody(event.toString())
            .build();

        sqsAsyncClient.sendMessage(sendMessageRequest)
            .thenAccept(response ->
                log.info("✅ Internal transfer message successfully sent to SQS FIFO [messageId={}]", response.messageId())
            )
            .exceptionally(ex -> {
                log.error("❌ Failed to send internal transfer message to SQS FIFO", ex);
                return null;
            });
    }
}