package org.example.accountprocessing.service;

import org.example.accountprocessing.dto.ClientTransactionEvent;
import org.example.accountprocessing.entity.Account;
import org.example.accountprocessing.entity.Card;
import org.example.accountprocessing.entity.Payment;
import org.example.accountprocessing.entity.Transaction;
import org.example.accountprocessing.enums.TransactionStatus;
import org.example.accountprocessing.repository.AccountRepository;
import org.example.accountprocessing.repository.CardRepository;
import org.example.accountprocessing.repository.PaymentRepository;
import org.example.accountprocessing.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final PaymentRepository paymentRepository;
    private final CardRepository cardRepository;


    private static final int transactionLimit = 100;

    private static final Duration transactionPeriod = Duration.ofDays(1);

    public TransactionService(AccountRepository accountRepository,
                              TransactionRepository transactionRepository,
                              PaymentRepository paymentRepository, CardRepository cardRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.paymentRepository = paymentRepository;
        this.cardRepository = cardRepository;
    }

    public void processTransaction(ClientTransactionEvent event) {
        Account account = accountRepository.findById(event.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Card card = cardRepository.findById(event.getAccountId())
                .orElseThrow(() -> new RuntimeException("card not found"));



        Instant from = Instant.now().minus(transactionPeriod);
        long txCount = transactionRepository.countByCardIdAndTimestampAfter(event.getCardId(), from);
        if (txCount >= transactionLimit) {
            account.setRecalc(true);
            accountRepository.save(account);
            return;
        }

        if (Objects.equals(event.getType(), "credit")) {
            account.setBalance(account.getBalance().add(event.getAmount()));

            if (account.getRecalc()) {
                createOrUpdatePaymentSchedule(account, event.getDate());
            }

        } else if (Objects.equals(event.getType(), "debit")) {
            account.setBalance(account.getBalance().subtract(event.getAmount()));
        }

        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setCard(card);
        tx.setType(event.getType());
        tx.setAmount(event.getAmount());
        tx.setStatus(TransactionStatus.ALLOWED);
        tx.setTimestamp(event.getDate());
        transactionRepository.save(tx);

        accountRepository.save(account);
    }

    private void createOrUpdatePaymentSchedule(Account account, LocalDateTime txDate) {
        LocalDate paymentDay = txDate.toLocalDate().plusMonths(1).withDayOfMonth(5); // например 5-е число
        Payment payment = new Payment();
        payment.setAccount(account);
        payment.setPaymentDate(paymentDay.atStartOfDay());
        payment.setAmount(calculateMonthlyPayment(account.getBalance(), account.getInterestRate(), 12));
        paymentRepository.save(payment);
    }

    private BigDecimal calculateMonthlyPayment(BigDecimal s, BigDecimal annualRate, int months) {
        BigDecimal i = annualRate.divide(BigDecimal.valueOf(12), RoundingMode.HALF_UP);
        BigDecimal onePlusI = BigDecimal.ONE.add(i);
        BigDecimal numerator = s.multiply(i).multiply(onePlusI.pow(months));
        BigDecimal denominator = onePlusI.pow(months).subtract(BigDecimal.ONE);
        return numerator.divide(denominator, RoundingMode.HALF_UP);
    }
}
