package com.jcondotta.cards.application.usecase.activate_card;

import com.jcondotta.cards.domain.valueobjects.CardId;

public interface ActivateCardUseCase {

    void execute(CardId cardId);
}
