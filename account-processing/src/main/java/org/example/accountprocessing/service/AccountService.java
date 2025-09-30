package org.example.accountprocessing.service;

import org.example.accountprocessing.dto.ClientProductEvent;
import org.example.accountprocessing.entity.Account;
import org.example.accountprocessing.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void createProduct(ClientProductEvent event) {
        Account account = new Account();
        account.setClientId(event.getClientId());
        account.setProductId(event.getProductId());
        account.setBalance(event.getInitialBalance());
        account.setInterestRate(event.getInterestRate());
        account.setRecalc(event.getRecalc());
        accountRepository.save(account);
    }
}
