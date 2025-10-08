package org.example.aspectservice.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.aspectservice.entity.CacheEntry;
import org.example.aspectservice.service.CacheService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
public class CacheAspect {

    private final CacheService cacheService;

    public CacheAspect(CacheService cacheService) {
        this.cacheService = cacheService;
    }


    @Around("@annotation(org.example.aspectservice.annotation.Cached)")
    public Object cache(ProceedingJoinPoint joinPoint) throws Throwable {
        return cacheService.getCache(joinPoint);
    }
}
