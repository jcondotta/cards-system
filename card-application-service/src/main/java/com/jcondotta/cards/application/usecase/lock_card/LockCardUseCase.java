package com.jcondotta.cards.application.usecase.lock_card;

import com.jcondotta.cards.domain.valueobjects.CardId;

public interface LockCardUseCase {

    void execute(CardId cardId);
}
