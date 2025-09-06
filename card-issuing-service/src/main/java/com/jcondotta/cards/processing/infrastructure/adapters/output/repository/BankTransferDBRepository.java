package com.jcondotta.cards.processing.infrastructure.adapters.output.repository;

import com.jcondotta.cards.application.ports.output.repository.CardRepository;
import com.jcondotta.cards.domain.entity.Card;
import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.mapper.CardMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class BankTransferDBRepository implements CardRepository {

    private final SpringBankTransferRepository springBankTransferRepository;
    private final CardMapper cardMapper;

    @Override
    public void save(Card card) {
        springBankTransferRepository.save(cardMapper.toEntity(card));
    }
}
