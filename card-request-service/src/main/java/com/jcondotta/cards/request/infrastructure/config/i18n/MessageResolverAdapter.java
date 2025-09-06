package com.jcondotta.cards.request.infrastructure.config.i18n;

import com.jcondotta.cards.application.ports.output.i18n.MessageResolverPort;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Optional;

@Component
public class MessageResolverAdapter implements MessageResolverPort {

    private final MessageSource messageSource;

    public MessageResolverAdapter(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @Override
    public Optional<String> resolveMessage(String messageCode, Object[] args, Locale locale) {
        return Optional.ofNullable(
            messageSource.getMessage(messageCode, args, messageCode, locale)
        );
    }
}