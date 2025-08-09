package com.jcondotta.cards.request.interfaces.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public record CardRestRequest(

    @NotNull
    UUID bankAccountId,

    @NotBlank
    String cardholderName,

    @Pattern(regexp = "^[A-Z]{3}$")
    String currency
) {}