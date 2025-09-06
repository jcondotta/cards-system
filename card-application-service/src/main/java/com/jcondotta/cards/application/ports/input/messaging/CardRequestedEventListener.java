package com.jcondotta.cards.application.ports.input.messaging;

public interface CardRequestedEventListener<T> {

    void consume(T envelope);
}