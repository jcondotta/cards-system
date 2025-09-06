package com.jcondotta.cards.request.interfaces.rest;

import com.jcondotta.cards.request.interfaces.rest.model.CardRestRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.UUID;

@RequestMapping("${api.v1.cards.root-path}")
public interface CardRequestController {

    String CARD_REQUEST_ACCEPTED_MESSAGE = "Your request has been successfully received and will be processed shortly.";

    @ResponseStatus(HttpStatus.ACCEPTED)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<String> requestCard(
        @Valid @RequestBody CardRestRequest request,
        @RequestHeader(name = "X-Idempotency-Key") UUID idempotencyKey,
        Locale locale
    );
}