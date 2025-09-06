package com.jcondotta.cards.application.ports.output.messaging;


import com.jcondotta.cards.domain.events.CardRequestedEvent;

public interface CardRequestedEventProducer {

    void send(CardRequestedEvent event);
}