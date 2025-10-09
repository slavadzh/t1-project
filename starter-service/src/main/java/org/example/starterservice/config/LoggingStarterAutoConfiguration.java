package org.example.starterservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.starterservice.aspects.*;
import org.example.starterservice.repository.ErrorLogRepository;
import org.example.starterservice.service.CacheService;
import org.example.starterservice.service.HttpService;
import org.example.starterservice.service.LogProducer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@AutoConfiguration
@ConditionalOnClass(KafkaTemplate.class)
public class LoggingStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public LogProducer logProducer(KafkaTemplate<String, String> kafkaTemplate,
                                   ErrorLogRepository repository,
                                   ObjectMapper mapper) {
        return new LogProducer(kafkaTemplate, repository, mapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public HttpService httpService(ObjectMapper mapper) {
        return new HttpService(mapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public CacheService cacheService() {
        return new CacheService();
    }

    @Bean
    @ConditionalOnMissingBean
    public LogDatasourceErrorAspect logDatasourceErrorAspect(LogProducer logProducer) {
        return new LogDatasourceErrorAspect(logProducer);
    }

    @Bean
    @ConditionalOnMissingBean
    public HttpIncomeAspect httpIncomeAspect(HttpService httpService) {
        return new HttpIncomeAspect(httpService);
    }

    @Bean
    @ConditionalOnMissingBean
    public HttpOutcomeAspect httpOutcomeAspect(HttpService httpService) {
        return new HttpOutcomeAspect(httpService);
    }

    @Bean
    @ConditionalOnMissingBean
    public MetricAspect metricAspect(KafkaTemplate<String, String> kafkaTemplate, HttpService httpService) {
        return new MetricAspect(kafkaTemplate, httpService);
    }

    @Bean
    @ConditionalOnMissingBean
    public CacheAspect cacheAspect(CacheService cacheService) {
        return new CacheAspect(cacheService);
    }
}
