package com.jcondotta.cards.application.usecase.issue_card;


import com.jcondotta.cards.application.usecase.issue_card.model.IssueCardCommand;

public interface IssueRequestedCardUseCase {

    void execute(IssueCardCommand command);
}