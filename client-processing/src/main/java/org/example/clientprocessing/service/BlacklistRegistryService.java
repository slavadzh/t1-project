package org.example.clientprocessing.service;

import org.example.clientprocessing.entity.BlacklistRegistry;
import org.springframework.stereotype.Service;
import org.example.clientprocessing.repository.BlacklistRegistryRepository;

import java.util.Optional;

@Service
public class BlacklistRegistryService {

    private final BlacklistRegistryRepository blacklistRegistryRepository;

    public BlacklistRegistryService(BlacklistRegistryRepository blacklistRegistryRepository) {
        this.blacklistRegistryRepository = blacklistRegistryRepository;
    }

    public boolean isBlacklisted(String documentId) {
        Optional<BlacklistRegistry> blacklistRegistry =
                blacklistRegistryRepository.findByDocumentId(documentId);

        return blacklistRegistry.isPresent();
    }
}
