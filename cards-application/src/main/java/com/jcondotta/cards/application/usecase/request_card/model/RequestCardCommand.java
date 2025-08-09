package com.jcondotta.cards.application.usecase.request_card.model;

import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.CardholderName;

public record RequestCardCommand(BankAccountId bankAccountId, CardholderName cardholderName){

}
