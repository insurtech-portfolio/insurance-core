package com.insurtech.insurancecore.customer.service;

import com.insurtech.insurancecore.customer.repository.PartyRepository;
import com.insurtech.insurancecore.customer.repository.NaturalPersonRepository;
import com.insurtech.insurancecore.customer.repository.LegalEntityRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CustomerServiceTests {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PartyRepository partyRepository;

    @Autowired
    private NaturalPersonRepository naturalPersonRepository;

    @Autowired
    private LegalEntityRepository legalEntityRepository;

    @Test
    void shouldCreateNaturalPerson() {
        UUID partyId = customerService.createNaturalPerson(
                "juan@example.com",
                "1122334455",
                "Juan",
                "Perez",
                LocalDate.of(1990, 5, 15)
        );

        assertTrue(partyRepository.existsById(partyId));
        assertTrue(naturalPersonRepository.existsById(partyId));
        assertFalse(legalEntityRepository.existsById(partyId));
    }

    @Test
    void shouldCreateLegalEntity() {
        UUID partyId = customerService.createLegalEntity(
                "contacto@empresa.com",
                "1144556677",
                "Empresa Argentina S.A.",
                "Empresa Argentina"
        );

        assertTrue(partyRepository.existsById(partyId));
        assertTrue(legalEntityRepository.existsById(partyId));
        assertFalse(naturalPersonRepository.existsById(partyId));
    }
}
