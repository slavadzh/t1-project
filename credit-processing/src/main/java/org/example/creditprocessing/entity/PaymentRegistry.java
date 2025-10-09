package org.example.creditprocessing.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payment_registry")
public class PaymentRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_registry_id", nullable = false)
    private ProductRegistry productRegistry;

    private LocalDate paymendDate;

    @Column(nullable = false)
    private BigDecimal amount;

    private BigDecimal interestRateAmount;
    private BigDecimal debtAmount;

    private Boolean expired;

    private LocalDate paymentExpirationDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductRegistry getProductRegistry() {
        return productRegistry;
    }

    public void setProductRegistry(ProductRegistry productRegistry) {
        this.productRegistry = productRegistry;
    }

    public LocalDate getPaymendDate() {
        return paymendDate;
    }

    public void setPaymendDate(LocalDate paymendDate) {
        this.paymendDate = paymendDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getInterestRateAmount() {
        return interestRateAmount;
    }

    public void setInterestRateAmount(BigDecimal interestRateAmount) {
        this.interestRateAmount = interestRateAmount;
    }

    public BigDecimal getDebtAmount() {
        return debtAmount;
    }

    public void setDebtAmount(BigDecimal debtAmount) {
        this.debtAmount = debtAmount;
    }

    public Boolean getExpired() {
        return expired;
    }

    public void setExpired(Boolean expired) {
        this.expired = expired;
    }

    public LocalDate getPaymentExpirationDate() {
        return paymentExpirationDate;
    }

    public void setPaymentExpirationDate(LocalDate paymentExpirationDate) {
        this.paymentExpirationDate = paymentExpirationDate;
    }
}
