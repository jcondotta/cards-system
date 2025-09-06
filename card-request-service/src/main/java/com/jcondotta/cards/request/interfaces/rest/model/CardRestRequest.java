package com.jcondotta.cards.request.interfaces.rest.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public record CardRestRequest(

    @NotNull
    UUID bankAccountId,

    @NotNull
    UUID accountHolderId,

    @NotBlank
    String nameOnCard,

    @Pattern(regexp = "^[A-Z]{3}$")
    String currency
) {}