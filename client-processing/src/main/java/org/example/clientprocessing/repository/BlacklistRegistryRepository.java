package org.example.clientprocessing.repository;

import org.example.clientprocessing.entity.BlacklistRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BlacklistRegistryRepository extends JpaRepository<BlacklistRegistry, Integer> {
    Optional<BlacklistRegistry> findByDocumentId(String documentId);
}
