package org.example.clientprocessing.controller;

import org.example.aspectservice.annotation.Metric;
import org.example.clientprocessing.dto.ClientProductDTO;
import org.example.clientprocessing.entity.ClientProduct;
import org.example.clientprocessing.service.ClientProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client-product")
public class ClientProductController {

    private final ClientProductService clientProductService;

    public ClientProductController(ClientProductService clientProductService) {
        this.clientProductService = clientProductService;
    }

    @GetMapping
    @Metric
    public ResponseEntity<?> findAll() throws InterruptedException {
        Thread.sleep(1000);
        return ResponseEntity.ok(clientProductService.findAll());
    }

    @PostMapping("/new")
    public ResponseEntity<?> save(@RequestBody ClientProductDTO clientProductDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError().getDefaultMessage());
        }

        clientProductService.save(clientProductDto);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody ClientProductDTO clientProductDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError().getDefaultMessage());
        }
        clientProductService.update(id, clientProductDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        clientProductService.delete(id);
        return ResponseEntity.ok().build();
    }
}
