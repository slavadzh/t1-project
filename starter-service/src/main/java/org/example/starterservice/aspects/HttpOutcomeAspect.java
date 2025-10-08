package org.example.starterservice.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.starterservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Aspect
public class HttpOutcomeAspect {

    @Value("${spring.application.name}")
    private String serviceName;

    private final HttpService httpService;

    public HttpOutcomeAspect(HttpService httpService) {
        this.httpService = httpService;
    }

    @AfterReturning(value = "@annotation(org.example.starterservice.annotation.HttpOutcomeRequestLog)", returning = "result")
    public void logHttpOutcome(JoinPoint joinPoint, Object result) throws Exception {
        System.out.println("HttpOutcomeLog : " + "[" + serviceName + "] " + httpService.getJsonMessageOutcome(joinPoint, result));
    }
}
