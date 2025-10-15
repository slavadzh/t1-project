package org.example.accountprocessing.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AccountConsumer {

    @KafkaListener(topics = "client_products")
    public void consume(Map<String, Object> event) {

    }
}
