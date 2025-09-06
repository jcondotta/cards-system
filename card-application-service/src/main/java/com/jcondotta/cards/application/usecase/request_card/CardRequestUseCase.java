package com.jcondotta.cards.application.usecase.request_card;

import com.jcondotta.cards.application.usecase.request_card.model.CardRequestCommand;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;

public interface CardRequestUseCase {

    void execute(CardRequestCommand command, IdempotencyKey idempotencyKey);
}
