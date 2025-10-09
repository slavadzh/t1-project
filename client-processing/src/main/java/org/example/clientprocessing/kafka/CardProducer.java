package org.example.clientprocessing.kafka;

import org.example.clientprocessing.dto.CardCreateRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class CardProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public CardProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendCardRequest(CardCreateRequest request) {
        kafkaTemplate.send("client_cards", request);
    }
}
