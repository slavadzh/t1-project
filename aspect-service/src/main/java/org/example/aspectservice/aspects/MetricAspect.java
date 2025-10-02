package org.example.aspectservice.aspects;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.aspectservice.annotation.Metric;
import org.example.aspectservice.service.HttpService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class MetricAspect {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${spring.application.name}")
    private String serviceName;

    public MetricAspect(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Around("@annotation(org.example.aspectservice.annotation.Metric)")
    public Object measureTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - start;

        var message = HttpService.getJsonMessageMetrics(joinPoint, duration);
        kafkaTemplate.send("service_logs", serviceName, message);
        System.out.println("превышение лимита to Kafka: " + message);

        return result;
    }
}
