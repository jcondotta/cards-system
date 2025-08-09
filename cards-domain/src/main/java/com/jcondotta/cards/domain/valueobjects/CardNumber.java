package com.jcondotta.cards.domain.valueobjects;

public record CardNumber(String value) {

    public CardNumber {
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

    public static CardNumber of(String value) {
        return new CardNumber(value);
    }

    @Override
    public String toString() {
        return value;
    }
}