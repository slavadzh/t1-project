package org.example.clientprocessing.controller;

import org.example.clientprocessing.dto.ClientDTO;
import org.example.clientprocessing.service.ClientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/{id}")
    public ClientDTO getClient(@PathVariable("id") Long id) {
        return clientService.findById(id);
    }
}
