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
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientProductService {

    private final ClientProductRepository clientProductRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;
    private final ClientProductProducer producer;;

    public ClientProductService(ClientProductRepository clientProductRepository, ClientRepository clientRepository, ProductRepository productRepository, ClientProductProducer producer, DataSource dataSource) {
        this.clientProductRepository = clientProductRepository;
        this.clientRepository = clientRepository;
        this.productRepository = productRepository;
        this.producer = producer;
    }

    public List<ClientProductDTO> findAll() {
        return clientProductRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public void save(ClientProductDTO clientProductDTO) {

        Product product = productRepository.findById(clientProductDTO.getProductId()).orElseThrow(
                () -> new RuntimeException("продукт не найден")
        );

        Client client = clientRepository.findById(clientProductDTO.getClientId()).orElseThrow(
                () -> new RuntimeException("клиент не найден")
        );
        
        ClientProduct clientProduct = new ClientProduct();
        clientProduct.setClient(client);
        clientProduct.setProduct(product);
        clientProduct.setOpenDate(LocalDateTime.now());
        clientProduct.setStatus(clientProductDTO.getProductStatus());
        clientProductRepository.save(clientProduct);

        if (product.getKey() == ProductKey.DC ||
                product.getKey() == ProductKey.CC ||
                product.getKey() == ProductKey.NS ||
                product.getKey() == ProductKey.PENS) {
            producer.sendToClientProducts(clientProductDTO);
        } else if (product.getKey() == ProductKey.IPO ||
                product.getKey() == ProductKey.PC ||
                product.getKey() == ProductKey.AC) {
            producer.sendToClientCreditProducts(clientProductDTO);
        }
    }

    public void update(Long id, ClientProductDTO clientProductDTO) {
        ClientProduct clientProduct = clientProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ClientProduct not found"));

        clientProduct.setStatus(clientProductDTO.getProductStatus());
        clientProductRepository.save(clientProduct);
    }

    public void delete(Long id) {
        clientProductRepository.deleteById(id);
    }

    private ClientProductDTO toDto(ClientProduct clientProduct) {
        ClientProductDTO clientProductDTO = new ClientProductDTO();
        clientProductDTO.setClientId(clientProduct.getClient().getId());
        clientProductDTO.setProductId(clientProduct.getProduct().getId());
        clientProductDTO.setProductStatus(clientProduct.getStatus());
        return clientProductDTO;
    }
}
