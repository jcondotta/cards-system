package com.jcondotta.cards.request.interfaces.rest.mapper;

import com.jcondotta.cards.application.usecase.request_card.model.CardRequestCommand;
import com.jcondotta.cards.domain.enums.Currency;
import com.jcondotta.cards.domain.valueobjects.AccountHolderId;
import com.jcondotta.cards.domain.valueobjects.BankAccountId;
import com.jcondotta.cards.domain.valueobjects.NameOnCard;
import com.jcondotta.cards.request.interfaces.rest.model.CardRestRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
    componentModel = "spring",
    imports = {
        BankAccountId.class,
        AccountHolderId.class,
        NameOnCard.class,
        Currency.class
    }
)
public interface CardRequestRestMapper {

    @Mapping(target = "bankAccountId", expression = "java(BankAccountId.of(request.getBankAccountId()))")
    @Mapping(target = "accountHolderId", expression = "java(AccountHolderId.of(request.getAccountHolderId()))")
    @Mapping(target = "nameOnCard", expression = "java(NameOnCard.of(request.getNameOnCard()))")
    @Mapping(target = "currency", expression = "java(Currency.valueOf(request.getCurrency()))")
    CardRequestCommand toCommand(CardRestRequest request);
}
