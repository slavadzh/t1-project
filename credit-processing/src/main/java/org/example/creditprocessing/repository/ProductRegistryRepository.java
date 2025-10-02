package org.example.creditprocessing.repository;

import org.example.creditprocessing.entity.ProductRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRegistryRepository extends JpaRepository<ProductRegistry, Integer> {

    ProductRegistry findByClientId(Long clientId);
}
