package org.example.creditprocessing.kafka;

import org.example.creditprocessing.dto.CreditProductRequestEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CreditConsumer {

    @KafkaListener(topics = "client_credit_products")
    public void consumeClientCreditProducts(CreditProductRequestEvent event) {
        System.out.println("Получено сообщение из client_credit_products: " + event);
    }
}
