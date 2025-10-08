package org.example.clientprocessing.controller;

import org.example.clientprocessing.dto.RegistrationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.clientprocessing.service.BlacklistRegistryService;
import org.example.clientprocessing.service.RegistrationService;

@RestController
@RequestMapping("/reg")
public class RegistrationController {

    public final RegistrationService registrationService;
    public final BlacklistRegistryService blacklistRegistryService;
    public RegistrationController(RegistrationService registrationService, BlacklistRegistryService blacklistRegistryService) {
        this.registrationService = registrationService;
        this.blacklistRegistryService = blacklistRegistryService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistrationRequest registrationRequest) {
        if(blacklistRegistryService.isBlacklisted(registrationRequest.documentId())) {
            registrationService.save(registrationRequest);
            return ResponseEntity.ok("пользователь создан");
        }
        return ResponseEntity.badRequest().body("Клиент в черном списке");
    }
}
