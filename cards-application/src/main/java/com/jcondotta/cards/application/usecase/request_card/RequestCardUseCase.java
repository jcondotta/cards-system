package com.jcondotta.cards.application.usecase.request_card;

import com.jcondotta.cards.application.usecase.request_card.model.RequestCardCommand;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;

public interface RequestCardUseCase {

    void execute(RequestCardCommand command, IdempotencyKey idempotencyKey);
}
