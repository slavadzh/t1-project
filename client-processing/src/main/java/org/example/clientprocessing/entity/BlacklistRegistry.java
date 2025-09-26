package org.example.clientprocessing.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "black_list_registry")
public class BlacklistRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public String documentType;

    public String documentId;

    public LocalDateTime blacklistedAt;

    public String reason;

    public String blacklistExpirationDate;
}
