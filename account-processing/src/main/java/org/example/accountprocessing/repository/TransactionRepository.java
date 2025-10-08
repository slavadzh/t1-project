package org.example.accountprocessing.repository;

import org.example.accountprocessing.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.time.Instant;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    long countByCardIdAndTimestampAfter(Long cardId, Instant after);
}
