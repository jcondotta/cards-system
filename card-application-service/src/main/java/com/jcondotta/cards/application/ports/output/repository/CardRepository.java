package com.jcondotta.cards.application.ports.output.repository;

import com.jcondotta.cards.domain.entity.Card;

public interface CardRepository {

    void save(Card card);
}
