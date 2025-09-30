package org.example.accountprocessing.service;

import org.example.accountprocessing.entity.Account;
import org.example.accountprocessing.entity.Card;
import org.example.accountprocessing.repository.AccountRepository;
import org.example.accountprocessing.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final AccountRepository accountRepository;
    public CardService(CardRepository cardRepository, AccountRepository accountRepository) {
        this.cardRepository = cardRepository;
        this.accountRepository = accountRepository;
    }

    public void checkAndCreateCard(Map<String, Object> request) {

        Account account = (Account) accountRepository.findById( (Long) request.get("accountId"))
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getStatus().equals("BLOCKED")) {
            throw new RuntimeException("Account is blocked, no allow to create card");
        }

        Card card = new Card();
        card.setAccount(account);
        card.setCardId(UUID.randomUUID().toString());
        card.setStatus("ACTIVE");
        card.setPaymentSystem(request.get("paymentSystem").toString());
        cardRepository.save(card);
    }
}
