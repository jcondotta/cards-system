package com.jcondotta.cards.processing.infrastructure.adapters.input.messaging;

import lombok.Data;
import org.springframework.messaging.handler.annotation.Payload;

@Data
public class CardRequestedMessageEnvelope{

    private String payload;

    public CardRequestedMessageEnvelope(@Payload String payload) {
        this.payload = payload;
    }
}



