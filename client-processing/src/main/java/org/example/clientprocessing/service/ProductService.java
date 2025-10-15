package org.example.clientprocessing.service;

import org.example.aspectservice.annotation.Cached;
import org.example.clientprocessing.dto.ProductDTO;
import org.example.clientprocessing.entity.Product;
import org.example.clientprocessing.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Cached
    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }



    public void save(ProductDTO productDto) {
        productRepository.save(toEntity(productDto));
    }



    public void update(Long id, ProductDTO productDto) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new RuntimeException("продукт не найден"));
        product.setName(productDto.getName());
        product.setProductId(productDto.getProductId());
        product.setKey(productDto.getKey());
        product.setCreateDate(productDto.getCreateDate());
        productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    private Product toEntity(ProductDTO productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setProductId(productDto.getProductId());
        product.setKey(productDto.getKey());
        product.setCreateDate(productDto.getCreateDate());
        return product;
    }

    private ProductDTO toDto(Product product) {
        ProductDTO productDto = new ProductDTO();
        productDto.setName(product.getName());
        productDto.setProductId(product.getProductId());
        productDto.setKey(product.getKey());
        productDto.setCreateDate(product.getCreateDate());
        return productDto;
    }
}
