package com.jcondotta.cards.request.interfaces.rest;

import com.jcondotta.cards.application.usecase.request_card.RequestCardUseCase;
import com.jcondotta.cards.application.usecase.request_card.model.RequestCardCommand;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.CardholderName;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Validated
@RestController
@AllArgsConstructor
public class RequestCardControllerImpl implements RequestCardController {

    private final RequestCardUseCase useCase;

    @Override
    public ResponseEntity<String> requestInternalBankTransfer(CardRestRequest request, UUID idempotencyKey) {
        var requestCardCommand = new RequestCardCommand(BankAccountId.of(request.bankAccountId()), CardholderName.of(request.cardholderName()));

        useCase.execute(requestCardCommand, IdempotencyKey.of(idempotencyKey));

        return ResponseEntity.status(HttpStatus.ACCEPTED)
            .body("Your request has been successfully received and will be processed shortly.");
    }
}