package com.jcondotta.cards.application.usecase.cancel_card;

import com.jcondotta.cards.domain.valueobjects.CardId;

public interface CancelCardUseCase {

    void execute(CardId cardId);
}
