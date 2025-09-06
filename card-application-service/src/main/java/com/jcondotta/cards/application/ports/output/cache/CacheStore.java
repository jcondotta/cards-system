package com.jcondotta.cards.application.ports.output.cache;

import java.util.Optional;
import java.util.function.Supplier;

public interface CacheStore<V> {

    void put(String cacheKey, V cacheValue);

    void putIfAbsent(String cacheKey, V cacheValue);

    Optional<V> getIfPresent(String cacheKey);

    default V get(String cacheKey) {
        return getIfPresent(cacheKey).orElse(null);
    }

    Optional<V> getWithFallback(String cacheKey, Supplier<Optional<V>> supplier);
}