package org.example.clientprocessing.service;

import org.example.clientprocessing.dto.ClientDTO;
import org.example.clientprocessing.dto.ProductDTO;
import org.example.clientprocessing.entity.Client;
import org.example.clientprocessing.entity.Product;
import org.example.clientprocessing.repository.ClientRepository;
import org.example.clientprocessing.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Client not found"));
        ClientDTO clientDTO = new ClientDTO();
        clientDTO.setClientId(client.getClientId());
        return clientDTO;
    }
}
