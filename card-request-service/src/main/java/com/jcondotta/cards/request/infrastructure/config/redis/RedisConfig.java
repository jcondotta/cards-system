package com.jcondotta.cards.request.infrastructure.config.redis;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcondotta.cards.application.ports.output.cache.CacheStore;
import com.jcondotta.cards.application.usecase.shared.model.IdempotencyRecord;
import com.jcondotta.cards.request.interfaces.cache.RedisCacheStore;
import org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
public class RedisConfig {

    @Bean
    public CacheStore<IdempotencyRecord> cacheStore(
        RedisTemplate<String, IdempotencyRecord> redisTemplate, RedissonClient redissonClient) {
        return new RedisCacheStore<>(redisTemplate, redissonClient, Duration.ofHours(24), IdempotencyRecord.class);
    }

    @Bean
    public RedisTemplate<String, IdempotencyRecord> redisTemplate(RedisConnectionFactory connectionFactory, ObjectMapper objectMapper) {
        var redisTemplate = new RedisTemplate<String, IdempotencyRecord>();
        redisTemplate.setConnectionFactory(connectionFactory);

        Jackson2JsonRedisSerializer<IdempotencyRecord> serializer = new Jackson2JsonRedisSerializer<>(objectMapper, IdempotencyRecord.class);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(serializer);

        redisTemplate.afterPropertiesSet();

        return redisTemplate;
    }
}