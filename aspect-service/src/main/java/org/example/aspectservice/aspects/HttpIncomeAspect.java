package org.example.aspectservice.aspects;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.aspectservice.entity.HttpLog;
import org.example.aspectservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Aspect
@Component
public class HttpIncomeAspect {

    @Value("${spring.application.name}")
    private String serviceName;

    @Before(value = "@annotation(org.example.aspectservice.annotation.HttpIncomeRequestLog)")
    public void logHttpIncome(JoinPoint joinPoint) throws Exception {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) return;
        System.out.println("HttpIncomeLog : " + "[" + serviceName + "] " + HttpService.getJsonMessageIncome(joinPoint, attributes));
    }
}
