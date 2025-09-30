package org.example.creditprocessing.repository;

import org.example.creditprocessing.entity.PaymentRegistry;
import org.example.creditprocessing.entity.ProductRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRegistryRepository extends JpaRepository<PaymentRegistry, Integer> {
    PaymentRegistry findByProductRegistry(ProductRegistry productRegistry);
}
