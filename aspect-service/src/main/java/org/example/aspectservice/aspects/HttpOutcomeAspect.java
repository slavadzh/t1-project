package org.example.aspectservice.aspects;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.aspectservice.annotation.HttpOutcomeRequestLog;
import org.example.aspectservice.entity.HttpLog;
import org.example.aspectservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Aspect
@Component
public class HttpOutcomeAspect {

    @Value("${spring.application.name}")
    private String serviceName;

    @AfterReturning(value = "@annotation(org.example.aspectservice.annotation.HttpOutcomeRequestLog)", returning = "result")
    public void logHttpOutcome(JoinPoint joinPoint, Object result) throws Exception {
        System.out.println("HttpOutcomeLog : " + "[" + serviceName + "] " + HttpService.getJsonMessageOutcome(joinPoint, result));
    }
}
