
package com.insurtech.insurancecore.customer.api.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record NaturalPersonResponse(
        UUID id,
        String customerType,
        String status,
        String email,
        String phone,
        String firstName,
        String lastName,
        LocalDate birthDate
) {
}
