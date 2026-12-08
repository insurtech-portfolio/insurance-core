package com.insurtech.insurancecore.customer.api.dto.response;

import java.util.UUID;

public record CustomerCreatedResponse(
        UUID id,
        String customerType
) {
}
