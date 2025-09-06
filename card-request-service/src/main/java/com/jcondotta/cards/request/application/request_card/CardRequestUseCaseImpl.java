package com.jcondotta.cards.request.application.request_card;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcondotta.cards.application.ports.output.cache.CacheStore;
import com.jcondotta.cards.application.ports.output.messaging.CardRequestedEventProducer;
import com.jcondotta.cards.application.usecase.request_card.CardRequestUseCase;
import com.jcondotta.cards.application.usecase.request_card.mapper.CardRequestCommandMapper;
import com.jcondotta.cards.application.usecase.request_card.model.CardRequestCommand;
import com.jcondotta.cards.application.usecase.shared.exceptions.IdempotencyKeyConflictException;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyKey;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyRecord;
import com.jcondotta.cards.request.interfaces.cache.IdempotencyCacheKey;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Service;

import java.time.Clock;

@Slf4j
@Service
@AllArgsConstructor
public class CardRequestUseCaseImpl implements CardRequestUseCase {

    private final CardRequestCommandMapper commandMapper;
    private final CacheStore<IdempotencyRecord> cacheStore;
    private final CardRequestedEventProducer messageProducer;

    private final ObjectMapper objectMapper;
    private final Clock clock;

    @Override
    public void execute(CardRequestCommand command, IdempotencyKey idempotencyKey) {
        log.info("Executing request card use case with idempotency key: {}", idempotencyKey.value());

        var idempotencyCacheKey = IdempotencyCacheKey.of(idempotencyKey);

        cacheStore.getIfPresent(idempotencyCacheKey)
            .ifPresentOrElse(cacheKey -> {
                var requestCardCommandHash = requestCardCommandHash(command);
                if(!cacheKey.requestHash().equals(requestCardCommandHash)){
                    log.warn("Idempotency key reuse with different payload. Skipping transfer request.");
                    throw new IdempotencyKeyConflictException(idempotencyKey);
                }
                else{
                    log.info("Idempotency key '{}' already processed, skipping transfer request.", idempotencyKey.value());
                }
            }, () -> {
                var cardRequestedEvent = commandMapper.toEvent(command, idempotencyKey, clock);
                messageProducer.send(cardRequestedEvent);

                cacheStore.put(idempotencyCacheKey, new IdempotencyRecord(
                    idempotencyCacheKey,
                    requestCardCommandHash(command),
                    clock.instant()
                ));
            });
    }

    private String requestCardCommandHash(CardRequestCommand command){
        try {
            return DigestUtils.sha256Hex(objectMapper.writeValueAsString(command));
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
