package org.example.clientprocessing.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import org.example.clientprocessing.enums.ProductKey;
import org.example.clientprocessing.enums.ProductStatus;
import org.example.clientprocessing.repository.ClientProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest
class ClientProductsMetricsTest {

    @Autowired
    private MeterRegistry meterRegistry;

    @MockitoBean
    private ClientProductRepository repository;

    @Test
    void gaugesReflectRepositoryCounts() {
        when(repository.countByStatusAndKey(eq(ProductStatus.ACTIVE), eq(ProductKey.DC))).thenReturn(7L);
        when(repository.countByStatusAndKey(eq(ProductStatus.ACTIVE), eq(ProductKey.CC))).thenReturn(3L);

        Double dc = meterRegistry.find("client_products_open_total")
                .tag("product_key", ProductKey.DC.name())
                .gauge()
                .value();

        Double cc = meterRegistry.find("client_products_open_total")
                .tag("product_key", ProductKey.CC.name())
                .gauge()
                .value();

        assertThat(dc).isEqualTo(7.0);
        assertThat(cc).isEqualTo(3.0);
    }
}


