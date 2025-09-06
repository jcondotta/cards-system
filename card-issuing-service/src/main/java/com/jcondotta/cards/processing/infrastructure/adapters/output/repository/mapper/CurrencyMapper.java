package com.jcondotta.cards.processing.infrastructure.adapters.output.repository.mapper;

import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.enums.CurrencyEntity;
import org.mapstruct.Mapper;

public interface CurrencyMapper {

    static Currency toDomain(CurrencyEntity entity) {
        return Currency.valueOf(entity.name());
    }

    static CurrencyEntity toEntity(Currency domain) {
        return CurrencyEntity.valueOf(domain.name());
    }
}
