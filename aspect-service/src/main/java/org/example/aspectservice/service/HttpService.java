package org.example.aspectservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.example.aspectservice.entity.ErrorLog;
import org.example.aspectservice.entity.HttpLog;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HttpService {

    @Value("${app.metric.limit-ms}")
    private static long limitMs;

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

    public static String getJsonMessageMetrics(JoinPoint joinPoint, long duration) throws JsonProcessingException {
        if (duration > limitMs) {
            ErrorLog log = new ErrorLog();
            log.setTimestamp(LocalDateTime.now());
            log.setMethodSignature(joinPoint.getSignature().toShortString());
            log.setLevel("WARNING");
            log.setParams(Arrays.toString(joinPoint.getArgs()));

            return mapper.writeValueAsString(log);
        }
        return null;
    }
}
