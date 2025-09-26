package org.example.accountprocessing.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    private LocalDateTime paymentDate;

    @Column(nullable = false)
    private BigDecimal amount;

    private Boolean isCredit;

    private LocalDateTime payedAt;

    private String type;
}
