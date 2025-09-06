package com.jcondotta.cards.processing.application.usecase.request_card;

import com.jcondotta.cards.application.ports.output.repository.CardRepository;
import com.jcondotta.cards.application.usecase.issue_card.IssueRequestedCardUseCase;
import com.jcondotta.cards.application.usecase.issue_card.mapper.IssueCardCommandMapper;
import com.jcondotta.cards.application.usecase.issue_card.model.IssueCardCommand;
import com.jcondotta.cards.domain.entity.Card;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Clock;

@Slf4j
@Component
@AllArgsConstructor
public class IssueRequestedCardUseCaseImpl implements IssueRequestedCardUseCase {

    private final CardRepository cardRepository;
    private final Clock clock;

    @Override
    public void execute(IssueCardCommand command) {
        log.info("Issuing requested card for bank account id: {} and account holder id: {}",
            command.bankAccountId(),
            command.accountHolderId());

        var card = Card.issueCard(
            command.bankAccountId(),
            command.accountHolderId(),
            command.nameOnCard(),
            command.currency(),
            clock
        );

        cardRepository.save(card);
    }
}
