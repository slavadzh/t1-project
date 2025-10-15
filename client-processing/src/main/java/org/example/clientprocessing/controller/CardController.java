package org.example.clientprocessing.controller;

import org.example.aspectservice.annotation.HttpIncomeRequestLog;
import org.example.clientprocessing.dto.CardCreateRequest;
import org.example.clientprocessing.kafka.CardProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CardProducer cardProducer;

    public CardController(CardProducer cardProducer) {
        this.cardProducer = cardProducer;
    }

    @PostMapping("/create")
    @HttpIncomeRequestLog
    public ResponseEntity<String> createCard(@RequestBody CardCreateRequest request) {
        cardProducer.sendCardRequest(request);
        return ResponseEntity.ok("Запрос на создание карты отправлен в Kafka (топик client_cards)");
    }
}
