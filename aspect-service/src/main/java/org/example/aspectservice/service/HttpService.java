package org.example.aspectservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.example.aspectservice.entity.HttpLog;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

public class HttpService {

    private static final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static String getJsonMessageOutcome(JoinPoint joinPoint, Object result) throws JsonProcessingException {
        HttpLog log = new HttpLog();
        log.setTimestamp(LocalDateTime.now());
        log.setMethodSignature(joinPoint.getSignature().toShortString());
        log.setUri(null);
        log.setArgs(joinPoint.getArgs() != null ? new String[]{mapper.writeValueAsString(joinPoint.getArgs())} : null);
        log.setBody(result != null ? mapper.writeValueAsString(result) : null);
        return mapper.writeValueAsString(log);
    }

    public static String getJsonMessageIncome(JoinPoint joinPoint, ServletRequestAttributes attributes) throws JsonProcessingException {
        HttpServletRequest request = attributes.getRequest();

        HttpLog log = new HttpLog();
        log.setTimestamp(LocalDateTime.now());
        log.setMethodSignature(joinPoint.getSignature().toShortString());
        log.setArgs(joinPoint.getArgs());
        log.setUri(request.getRequestURI());
        log.setMethod(request.getMethod());
        return mapper.writeValueAsString(log);
    }
}
