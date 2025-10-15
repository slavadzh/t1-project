package org.example.clientprocessing.metrics;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.example.clientprocessing.enums.ProductKey;
import org.example.clientprocessing.enums.ProductStatus;
import org.example.clientprocessing.repository.ClientProductRepository;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Configuration
public class ClientProductsMetrics {

    private final MeterRegistry meterRegistry;
    private final ClientProductRepository repository;

    public ClientProductsMetrics(MeterRegistry meterRegistry, ClientProductRepository repository) {
        this.meterRegistry = meterRegistry;
        this.repository = repository;
    }

    @PostConstruct
    public void registerGauges() {
        for (ProductKey key : ProductKey.values()) {
            Gauge.builder("client_products_open_total", () -> repository.countByStatusAndKey(ProductStatus.ACTIVE, key))
                    .description("Total open client products by product key")
                    .tag("product_key", key.name())
                    .register(meterRegistry);
        }
    }
}


