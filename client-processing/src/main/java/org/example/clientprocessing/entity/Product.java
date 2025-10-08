package org.example.clientprocessing.entity;

import org.example.clientprocessing.enums.ProductKey;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private ProductKey key;

    private LocalDate createDate;

    @Column(nullable = false, unique = true)
    private String productId;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<ClientProduct> clientProducts;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public List<ClientProduct> getClientProducts() {
        return clientProducts;
    }

    public void setClientProducts(List<ClientProduct> clientProducts) {
        this.clientProducts = clientProducts;
    }
}
