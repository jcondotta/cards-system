package com.jcondotta.cards.domain.valueobjects;

public record CardholderName(String value) {

    public static final int MAX_LENGTH = 32;

    public CardholderName {
//        Objects.requireNonNull(value, ValidationErrors.AccountHolder.NAME_NOT_NULL);
//
//        var normalized = StringUtils.normalizeSpace(value).trim();
//
//        if (StringUtils.isBlank(normalized)) {
//            throw new IllegalArgumentException(ValidationErrors.AccountHolder.NAME_NOT_BLANK);
//        }
//
//        if (normalized.length() > MAX_LENGTH) {
//            throw new IllegalArgumentException(ValidationErrors.AccountHolder.NAME_TOO_LONG);
//        }
//
//        value = normalized;
    }

    public static CardholderName of(String value) {
        return new CardholderName(value);
    }

    @Override
    public String toString() {
        return value;
    }
}