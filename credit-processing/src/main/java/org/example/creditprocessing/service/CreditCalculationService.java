package org.example.creditprocessing.service;

import org.example.creditprocessing.entity.PaymentRegistry;
import org.example.creditprocessing.entity.ProductRegistry;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CreditCalculationService {

    public List<PaymentRegistry> generatePaymentSchedule(ProductRegistry registry, BigDecimal loanAmount) {
        List<PaymentRegistry> schedule = new ArrayList<>();

        int n = registry.getMonthCount(); // количество месяцев
        double annualRate = registry.getInterestRate();
        double i = annualRate / 12.0 / 100.0; // месячная ставка
        BigDecimal A = BigDecimal.valueOf(
                loanAmount.doubleValue() * (i * Math.pow(1 + i, n)) / (Math.pow(1 + i, n) - 1)
        ).setScale(2, RoundingMode.HALF_UP);

        BigDecimal remainingDebt = loanAmount;

        for (int month = 1; month <= n; month++) {
            PaymentRegistry payment = new PaymentRegistry();
            payment.setProductRegistry(registry);
            payment.setPaymendDate(LocalDate.now().plusMonths(month));

            BigDecimal interestPart = remainingDebt.multiply(BigDecimal.valueOf(i))
                    .setScale(2, RoundingMode.HALF_UP);

            BigDecimal principalPart = A.subtract(interestPart)
                    .setScale(2, RoundingMode.HALF_UP);

            remainingDebt = remainingDebt.subtract(principalPart);

            payment.setAmount(A);
            payment.setInterestRateAmount(interestPart);
            payment.setDebtAmount(principalPart);
            payment.setExpired(false);
            payment.setPaymentExpirationDate(payment.getPaymendDate());

            schedule.add(payment);
        }
        return schedule;
    }
}
