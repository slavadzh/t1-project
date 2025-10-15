package org.example.clientprocessing.repository;

import org.example.clientprocessing.entity.ClientProduct;
import org.example.clientprocessing.enums.ProductKey;
import org.example.clientprocessing.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ClientProductRepository extends JpaRepository<ClientProduct, Long> {
    @Query("select count(cp) from ClientProduct cp where cp.status = :status and cp.product.key = :key")
    long countByStatusAndKey(@Param("status") ProductStatus status, @Param("key") ProductKey key);
}
