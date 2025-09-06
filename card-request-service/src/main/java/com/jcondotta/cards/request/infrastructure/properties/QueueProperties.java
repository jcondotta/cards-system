package com.jcondotta.cards.request.infrastructure.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "cloud.aws.sqs.queues")
public record QueueProperties(QueueInfo cardRequested) {

    public record QueueInfo(String queueName) {}

}