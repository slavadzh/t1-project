package org.example.accountprocessing.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ClientProductConsumer {

    @KafkaListener(topics = "client_products")
    public void consumeClientProducts(Map<String, Object> request) {
        System.out.println("Получено сообщение из client_products: " + request);
    }

    @KafkaListener(topics = "client_credit_products")
    public void consumeClientCreditProducts(Map<String, Object> request) {
        System.out.println("Получено сообщение из client_credit_products: " + request);
    }
}


