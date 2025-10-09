package org.example.accountprocessing.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentConsumer {

    @KafkaListener(topics =  "client_payments")
    public void consume(Map<String, Object> event) {

    }
}
