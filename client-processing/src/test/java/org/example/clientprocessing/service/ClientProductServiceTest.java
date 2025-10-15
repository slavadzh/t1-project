package org.example.clientprocessing.service;

import org.example.clientprocessing.dto.ClientProductDTO;
import org.example.clientprocessing.entity.Client;
import org.example.clientprocessing.entity.ClientProduct;
import org.example.clientprocessing.entity.Product;
import org.example.clientprocessing.enums.ProductKey;
import org.example.clientprocessing.kafka.ClientProductProducer;
import org.example.clientprocessing.repository.ClientProductRepository;
import org.example.clientprocessing.repository.ClientRepository;
import org.example.clientprocessing.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ClientProductServiceTest {

    private ClientProductRepository clientProductRepository;
    private ClientRepository clientRepository;
    private ProductRepository productRepository;
    private ClientProductProducer producer;

    private ClientProductService service;

    @BeforeEach
    void setUp() {
        clientProductRepository = mock(ClientProductRepository.class);
        clientRepository = mock(ClientRepository.class);
        productRepository = mock(ProductRepository.class);
        producer = mock(ClientProductProducer.class);

        service = new ClientProductService(clientProductRepository, clientRepository, productRepository, producer, null);
    }

    private ClientProductDTO buildDto(long clientId, long productId) {
        ClientProductDTO dto = new ClientProductDTO();
        dto.setClientId(clientId);
        dto.setProductId(productId);
        return dto;
    }

    private void mockClientAndProduct(long clientId, long productId, ProductKey key) {
        Client client = new Client();
        client.setId(clientId);
        Product product = new Product();
        product.setId(productId);
        product.setKey(key);

        when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(clientProductRepository.save(any(ClientProduct.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void save_routesToClientProducts_forDebitCardLikeProducts() {
        mockClientAndProduct(1L, 10L, ProductKey.DC);

        ClientProductDTO dto = buildDto(1L, 10L);
        service.save(dto);

        verify(producer, times(1)).sendToClientProducts(dto);
        verify(producer, never()).sendToClientCreditProducts(any());
        verify(clientProductRepository, times(1)).save(any(ClientProduct.class));
    }

    @Test
    void save_routesToClientCreditProducts_forCreditProducts() {
        mockClientAndProduct(2L, 20L, ProductKey.IPO);

        ClientProductDTO dto = buildDto(2L, 20L);
        service.save(dto);

        verify(producer, times(1)).sendToClientCreditProducts(dto);
        verify(producer, never()).sendToClientProducts(any());
        verify(clientProductRepository, times(1)).save(any(ClientProduct.class));
    }
}


