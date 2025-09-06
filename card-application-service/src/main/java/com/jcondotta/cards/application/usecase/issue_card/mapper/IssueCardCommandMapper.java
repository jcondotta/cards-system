package com.jcondotta.cards.application.usecase.issue_card.mapper;

import com.jcondotta.cards.application.usecase.issue_card.model.IssueCardCommand;
import com.jcondotta.cards.domain.events.CardRequestedEvent;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IssueCardCommandMapper {

    default IssueCardCommand fromEvent(CardRequestedEvent command) {
        return IssueCardCommand.of(
            command.bankAccountId(),
            command.accountHolderId(),
            command.nameOnCard(),
            command.currency(),
            command.requestedAt()
        );
    }
}
