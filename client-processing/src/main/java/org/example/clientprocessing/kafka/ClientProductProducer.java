package org.example.clientprocessing.kafka;

import org.example.clientprocessing.dto.ClientProductDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ClientProductProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ClientProductProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendToClientProducts(ClientProductDTO clientProductDto) {
        kafkaTemplate.send("client_products", clientProductDto);
    }

    public void sendToClientCreditProducts(ClientProductDTO clientProductDto) {
        kafkaTemplate.send("client_credit_products", clientProductDto);
    }
}
