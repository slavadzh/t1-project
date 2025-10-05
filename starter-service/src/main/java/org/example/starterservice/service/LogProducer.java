package org.example.starterservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.aspectj.lang.JoinPoint;
import org.example.starterservice.annotation.LogDatasourceError;
import org.example.starterservice.entity.ErrorLog;
import org.example.starterservice.repository.ErrorLogRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.StringWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

@Service
public class LogProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ErrorLogRepository errorLogRepository;
    private final ObjectMapper objectMapper;
    public LogProducer(KafkaTemplate<String, String> kafkaTemplate, ErrorLogRepository errorLogRepository, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.errorLogRepository = errorLogRepository;
        this.objectMapper = objectMapper;
    }

    public void send(String serviceName, ErrorLog errorLog) {
        try {
            String jsonMessage = objectMapper.writeValueAsString(errorLog);
            ProducerRecord<String, String> record =
                    new ProducerRecord<String, String>("service_logs", serviceName, jsonMessage);
            record.headers().add("type", errorLog.getLevel().getBytes());
            kafkaTemplate.send(record);
            System.out.println(record);
        } catch (Exception e) {
            errorLogRepository.save(errorLog);
        }
    }

    public static ErrorLog getErrorLog(JoinPoint joinPoint, LogDatasourceError logAnnotation, Throwable ex, StringWriter sw) {
        ErrorLog log = new ErrorLog();
        log.setTimestamp(LocalDateTime.now());
        log.setMethodSignature(joinPoint.getSignature().toShortString());
        log.setExceptionMessage(ex.getMessage());
        log.setStacktrace(sw.toString());
        log.setParams(Arrays.toString(joinPoint.getArgs()));
        log.setLevel(logAnnotation.level());
        return log;
    }
}
