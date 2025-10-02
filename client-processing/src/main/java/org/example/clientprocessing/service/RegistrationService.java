package org.example.clientprocessing.service;

import org.example.clientprocessing.dto.RegistrationRequest;
import org.example.clientprocessing.entity.Client;
import org.example.clientprocessing.entity.User;
import org.springframework.stereotype.Service;
import org.example.clientprocessing.repository.ClientRepository;
import org.example.clientprocessing.repository.UserRepository;

@Service
public class RegistrationService {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    public RegistrationService(ClientRepository clientRepository, UserRepository userRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    public void save(RegistrationRequest request) {
        User user = new User();
        user.setLogin(request.login());
        user.setEmail(request.email());
        user.setPassword(request.password());
        userRepository.save(user);

        Client client = new Client();
        client.setClientId(request.clientId());
        client.setUser(user);
        client.setFirstName(request.firstName());
        client.setMiddleName(request.middleName());
        client.setLastName(request.lastName());
        client.setDateOfBirth(request.dateOfBirth());
        client.setDocumentType(request.documentType());
        client.setDocumentId(request.documentId());
        clientRepository.save(client);
    }
}
