package com.insurtech.insurancecore.customer.service.model;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerDetails(
        UUID id,
        String customerType,
        String status,
        String email,
        String phone,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String legalName,
        String tradeName
) {}
