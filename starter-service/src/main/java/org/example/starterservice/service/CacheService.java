package org.example.starterservice.service;

import org.aspectj.lang.ProceedingJoinPoint;
import org.example.starterservice.entity.CacheEntry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {

    @Value("${app.cache.ttl-seconds}")
    private long ttlSeconds;

    private final Map<Object, CacheEntry> cache = new ConcurrentHashMap<>();
    public Object getCache(ProceedingJoinPoint joinPoint) throws Throwable {
        Object key;

        if (joinPoint.getArgs().length == 1) {
            key = joinPoint.getArgs()[0];
        } else {
            key = joinPoint.getArgs().hashCode();
        }

        CacheEntry entry = cache.get(key);
        if (entry != null && !entry.isExpired(ttlSeconds)) {
            System.out.println("Cache HIT for key=" + key);
            return entry.getValue();
        }

        Object result = joinPoint.proceed();

        cache.put(key, new CacheEntry(result));
        System.out.println("Cache PUT for key=" + key);
        return result;
    }
}
