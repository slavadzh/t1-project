package org.example.clientprocessing.dto;

import jakarta.persistence.*;
import org.example.clientprocessing.entity.ClientProduct;
import org.example.clientprocessing.enums.ProductKey;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ProductDTO {

    private String name;

    private ProductKey key;

    private LocalDate createDate;

    private String productId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductKey getKey() {
        return key;
    }

    public void setKey(ProductKey key) {
        this.key = key;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
