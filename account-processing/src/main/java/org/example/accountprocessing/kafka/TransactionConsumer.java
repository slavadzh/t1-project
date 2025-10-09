package org.example.accountprocessing.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TransactionConsumer {

    @KafkaListener(topics =  "client_transactions")
    public void consume(Map<String, Object> event) {

    }
}
