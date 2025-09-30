package org.example.clientprocessing.dto;

import org.example.clientprocessing.enums.DocumentType;

import java.time.LocalDate;

public record RegistrationRequest(
        String firstName,
        String middleName,
        String lastName,
        LocalDate dateOfBirth,
        DocumentType documentType,
        String documentId,
        String clientId,
        String email,
        String login,
        String password
) {}
