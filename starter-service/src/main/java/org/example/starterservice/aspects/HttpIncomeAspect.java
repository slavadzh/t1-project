package org.example.starterservice.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.starterservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
public class HttpIncomeAspect {

    @Value("${spring.application.name}")
    private String serviceName;

    private final HttpService httpService;

    public HttpIncomeAspect(HttpService httpService) {
        this.httpService = httpService;
    }

    @Before(value = "@annotation(org.example.starterservice.annotation.HttpIncomeRequestLog)")
    public void logHttpIncome(JoinPoint joinPoint) throws Exception {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) return;
        System.out.println("HttpIncomeLog : " + "[" + serviceName + "] " + httpService.getJsonMessageIncome(joinPoint, attributes));
    }
}
