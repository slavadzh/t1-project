package org.example.creditprocessing.service;

import jakarta.transaction.Transactional;
import org.example.creditprocessing.dto.CreditProductRequestEvent;
import org.example.creditprocessing.entity.PaymentRegistry;
import org.example.creditprocessing.entity.ProductRegistry;
import org.example.creditprocessing.repository.PaymentRegistryRepository;
import org.example.creditprocessing.repository.ProductRegistryRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@Service
public class CreditProductService {
    private final ProductRegistryRepository productRegistryRepo;
    private final PaymentRegistryRepository paymentRegistryRepo;
    private final CreditCalculationService calculationService;
    private final RestTemplate restTemplate;
    private final BigDecimal creditLimit; // из application.yml

    public CreditProductService(ProductRegistryRepository productRegistryRepo,
                                PaymentRegistryRepository paymentRegistryRepo,
                                CreditCalculationService calculationService,
                                @Value("${credit.limit}") BigDecimal creditLimit,
                                RestTemplate restTemplate) {
        this.productRegistryRepo = productRegistryRepo;
        this.paymentRegistryRepo = paymentRegistryRepo;
        this.calculationService = calculationService;
        this.restTemplate = restTemplate;
        this.creditLimit = creditLimit;
    }

    @Transactional
    public void processCreditRequest(CreditProductRequestEvent event) {
        String url = "http://client-service/api/clients/" + event.clientId;
        Map clientInfo = restTemplate.getForObject(url, Map.class);

        List<ProductRegistry> existing = (List<ProductRegistry>) productRegistryRepo.findByClientId(event.getClientId());

        BigDecimal totalDebt = existing == null ? BigDecimal.ZERO :
                existing.stream()
                        .filter(Objects::nonNull)
                        .flatMap(r -> {
                            Iterable<PaymentRegistry> it = (Iterable<PaymentRegistry>) paymentRegistryRepo.findByProductRegistry(r);
                            return it == null
                                    ? Stream.<PaymentRegistry>empty()
                                    : StreamSupport.stream(it.spliterator(), false);
                        })
                        .filter(Objects::nonNull)
                        .map(pr -> pr.getDebtAmount() != null ? pr.getDebtAmount() : BigDecimal.ZERO)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalDebt.add(event.requestedAmount).compareTo(creditLimit) > 0) {
            throw new IllegalStateException("Отказ: сумма кредитов превысит лимит");
        }

        ProductRegistry registry = new ProductRegistry();
        registry.setClientId(event.clientId);
        registry.setAccountId(event.accountId);
        registry.setProductId(event.productId);
        registry.setInterestRate(event.interestRate);
        registry.setOpenDate(LocalDate.now());
        registry.setMonthCount(event.monthCount);

        registry = productRegistryRepo.save(registry);

        List<PaymentRegistry> schedule = calculationService.generatePaymentSchedule(registry, event.requestedAmount);
        paymentRegistryRepo.saveAll(schedule);
    }
}
