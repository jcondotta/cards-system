package com.jcondotta.cards.request.infrastructure.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "cloud.aws.sqs.queues.cards-requested")
public record CardsRequestedQueueProperties(String queueUrl) {}
