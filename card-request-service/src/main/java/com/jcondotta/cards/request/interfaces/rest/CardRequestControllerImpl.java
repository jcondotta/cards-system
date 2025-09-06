package com.jcondotta.cards.request.interfaces.rest;

import com.jcondotta.cards.application.ports.output.i18n.MessageResolverPort;
import com.jcondotta.cards.application.usecase.request_card.CardRequestUseCase;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;
import com.jcondotta.cards.request.interfaces.rest.mapper.CardRequestRestMapper;
import com.jcondotta.cards.request.interfaces.rest.model.CardRestRequest;
import io.micrometer.core.annotation.Timed;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.UUID;

@Validated
@RestController
@AllArgsConstructor
public class CardRequestControllerImpl implements CardRequestController {

    private final CardRequestUseCase useCase;
    private final CardRequestRestMapper mapper;
    private final MessageResolverPort messageResolver;

    @Override
    @Timed(
        value = "card.request.time",
        description = "card request time measurement",
        percentiles = {0.5, 0.95, 0.99}
    )
    public ResponseEntity<String> requestCard(CardRestRequest request, UUID idempotencyKey, Locale locale) {
        var requestCardCommand = mapper.toCommand(request);
        useCase.execute(requestCardCommand, IdempotencyKey.of(idempotencyKey));

        return ResponseEntity.status(HttpStatus.ACCEPTED)
            .body(messageResolver.resolveMessage("card.request.accepted", locale)
                .orElse(CARD_REQUEST_ACCEPTED_MESSAGE));
    }
}