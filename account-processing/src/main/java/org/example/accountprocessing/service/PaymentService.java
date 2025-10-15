package org.example.accountprocessing.service;

import org.example.accountprocessing.dto.ClientPaymentEvent;
import org.example.accountprocessing.entity.Account;
import org.example.accountprocessing.entity.Payment;
import org.example.accountprocessing.repository.AccountRepository;
import org.example.accountprocessing.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final AccountRepository accountRepository;

    public PaymentService(PaymentRepository paymentRepository, AccountRepository accountRepository) {
        this.paymentRepository = paymentRepository;
        this.accountRepository = accountRepository;
    }

    public void processPayment(ClientPaymentEvent event) {
        Account account = accountRepository.findById(event.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        List<Payment> payments = paymentRepository.findByAccountId(account.getId());
        BigDecimal totalDebt = payments.stream()
                .filter(p -> p.getPayedAt() == null)
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (event.getAmount().compareTo(totalDebt) == 0) {
            account.setBalance(account.getBalance().subtract(totalDebt));
            accountRepository.save(account);

            for (Payment p : payments) {
                if (p.getPayedAt() == null) {
                    p.setPayedAt(LocalDateTime.now());
                    paymentRepository.save(p);
                }
            }
        }
    }
}
