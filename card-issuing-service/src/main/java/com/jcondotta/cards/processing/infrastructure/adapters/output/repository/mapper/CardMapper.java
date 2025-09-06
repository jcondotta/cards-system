package com.jcondotta.cards.processing.infrastructure.adapters.output.repository.mapper;

import com.jcondotta.cards.domain.entity.Card;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.entity.CardEntity;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.entity.CreatedAtEmbeddable;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.enums.CardStatusEntity;
import org.mapstruct.Mapper;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface CardMapper {

    default CardEntity toEntity(Card cardDomain){
        return Optional.ofNullable(cardDomain)
            .map(domain -> {
                var entity = new CardEntity();
                entity.setCardId(domain.getCardId().value());
                entity.setBankAccountId(domain.getBankAccountId().value());
                entity.setAccountHolderId(domain.getAccountHolderId().value());
                entity.setNameOnCard(domain.getNameOnCard().value());
                entity.setExpirationDate(domain.getExpirationDate().value());
                entity.setCreatedAt(CreatedAtEmbeddable.of(domain.getCreatedAt()));
                entity.setStatus(CardStatusEntity.ISSUED);
                entity.setCurrency(CurrencyMapper.toEntity(domain.getCurrency()));
                entity.setDailyPaymentLimit(domain.getDailyPaymentLimit().amount());
                entity.setDailyWithdrawalLimit(domain.getDailyWithdrawalLimit().amount());
                return entity;
            })
            .orElse(null);
    }
}
