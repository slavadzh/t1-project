package org.example.clientprocessing.controller;

import org.example.aspectservice.annotation.HttpOutcomeRequestLog;
import org.example.clientprocessing.dto.ProductDTO;
import org.example.clientprocessing.entity.Product;
import org.example.clientprocessing.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @HttpOutcomeRequestLog
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    @PostMapping("/new")
    @PreAuthorize("hasRole('MASTER')")
    public ResponseEntity<?> save(@RequestBody ProductDTO productDto, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError().getDefaultMessage());
        }

        productService.save(productDto);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('MASTER','GRAND_EMPLOYEE')")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody ProductDTO productDto, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError().getDefaultMessage());
        }

        productService.update(id, productDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('MASTER','GRAND_EMPLOYEE')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok().build();
    }

}
