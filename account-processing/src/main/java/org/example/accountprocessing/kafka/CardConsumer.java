package org.example.accountprocessing.kafka;

import org.example.accountprocessing.service.CardService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CardConsumer {

    private final CardService cardService;

    public CardConsumer(CardService cardService) {
        this.cardService = cardService;
    }

    @KafkaListener(topics = "client_cards")
    public void consume(Map<String, Object> request) {
        System.out.println("Получено сообщение из client_cards:" + request);
        cardService.checkAndCreateCard(request);
    }
}
