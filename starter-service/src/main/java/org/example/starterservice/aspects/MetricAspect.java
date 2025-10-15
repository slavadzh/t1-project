package org.example.starterservice.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.starterservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;


@Aspect
public class MetricAspect {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final HttpService httpService;

    @Value("${spring.application.name}")
    private String serviceName;

    public MetricAspect(KafkaTemplate<String, String> kafkaTemplate, HttpService httpService) {
        this.kafkaTemplate = kafkaTemplate;
        this.httpService = httpService;
    }

    @Around("@annotation(org.example.starterservice.annotation.Metric)")
    public Object measureTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - start;

        var message = httpService.getJsonMessageMetrics(joinPoint, duration);
        kafkaTemplate.send("service_logs", serviceName, message);
        System.out.println("превышение лимита to Kafka: " + message);

        return result;
    }
}
