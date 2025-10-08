package org.example.starterservice.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.starterservice.service.CacheService;
import org.springframework.stereotype.Component;

@Aspect
public class CacheAspect {

    private final CacheService cacheService;

    public CacheAspect(CacheService cacheService) {
        this.cacheService = cacheService;
    }


    @Around("@annotation(org.example.starterservice.annotation.Cached)")
    public Object cache(ProceedingJoinPoint joinPoint) throws Throwable {
        return cacheService.getCache(joinPoint);
    }
}
