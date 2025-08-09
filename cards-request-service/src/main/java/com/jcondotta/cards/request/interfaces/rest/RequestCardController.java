package com.jcondotta.cards.request.interfaces.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("${api.v1.cards.root-path}")
public interface RequestCardController {

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    ResponseEntity<String> requestInternalBankTransfer(@Valid @RequestBody CardRestRequest request, @RequestHeader(name = "X-Idempotency-Key") UUID idempotencyKey);
}