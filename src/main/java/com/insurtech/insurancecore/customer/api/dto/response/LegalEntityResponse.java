
package com.insurtech.insurancecore.customer.api.dto.response;

import java.util.UUID;

public record LegalEntityResponse(
        UUID id,
        String customerType,
        String status,
        String email,
        String phone,
        String legalName,
        String tradeName
) {
}