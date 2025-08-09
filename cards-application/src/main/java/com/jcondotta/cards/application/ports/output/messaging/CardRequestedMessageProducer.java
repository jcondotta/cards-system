package com.jcondotta.cards.application.ports.output.messaging;


import com.jcondotta.cards.domain.events.CardRequestedEvent;

public interface CardRequestedMessageProducer {

    void send(CardRequestedEvent event);
}