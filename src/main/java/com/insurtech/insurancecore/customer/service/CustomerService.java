package com.insurtech.insurancecore.customer.service;

import com.insurtech.insurancecore.customer.domain.Party;
import com.insurtech.insurancecore.customer.domain.PartyType;
import com.insurtech.insurancecore.customer.domain.NaturalPerson;
import com.insurtech.insurancecore.customer.domain.LegalEntity;
import com.insurtech.insurancecore.customer.repository.PartyRepository;
import com.insurtech.insurancecore.customer.repository.NaturalPersonRepository;
import com.insurtech.insurancecore.customer.repository.LegalEntityRepository;
import com.insurtech.insurancecore.customer.api.exception.CustomerNotFoundException;
import com.insurtech.insurancecore.customer.service.model.CustomerDetails;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class CustomerService {

    private final PartyRepository partyRepository;
    private final NaturalPersonRepository naturalPersonRepository;
    private final LegalEntityRepository legalEntityRepository;

    public CustomerService(
            PartyRepository partyRepository,
            NaturalPersonRepository naturalPersonRepository,
            LegalEntityRepository legalEntityRepository
    ) {
        this.partyRepository = partyRepository;
        this.naturalPersonRepository = naturalPersonRepository;
        this.legalEntityRepository = legalEntityRepository;
    }

    @Transactional
    public UUID createNaturalPerson(
            String email,
            String phone,
            String firstName,
            String lastName,
            LocalDate birthDate
    ) {
        Party party = Party.create(
                PartyType.NATURAL_PERSON,
                email,
                phone
        );

        party = partyRepository.save(party);

        NaturalPerson naturalPerson = NaturalPerson.create(
                party,
                firstName,
                lastName,
                birthDate
        );

        naturalPersonRepository.save(naturalPerson);

        return party.getId();
    }

    @Transactional
    public UUID createLegalEntity(
            String email,
            String phone,
            String legalName,
            String tradeName
    ) {
        Party party = Party.create(
                PartyType.LEGAL_ENTITY,
                email,
                phone
        );

        party = partyRepository.save(party);

        LegalEntity legalEntity = LegalEntity.create(
                party,
                legalName,
                tradeName
        );

        legalEntityRepository.save(legalEntity);

        return party.getId();
    }

    @Transactional(readOnly = true)
    public CustomerDetails findCustomerById(UUID id) {
        Party party = partyRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        if (party.getPartyType() == PartyType.NATURAL_PERSON) {
            NaturalPerson naturalPerson = naturalPersonRepository.findById(id)
                    .orElseThrow(() -> new IllegalStateException(
                            "La persona física no tiene su especialización correspondiente"
                    ));

            return new CustomerDetails(
                    party.getId(),
                    party.getPartyType().name(),
                    party.getStatus().name(),
                    party.getEmail(),
                    party.getPhone(),
                    naturalPerson.getFirstName(),
                    naturalPerson.getLastName(),
                    naturalPerson.getBirthDate(),
                    null,
                    null
            );
        }

        LegalEntity legalEntity = legalEntityRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        "La persona jurídica no tiene su especialización correspondiente"
                ));

        return new CustomerDetails(
                party.getId(),
                party.getPartyType().name(),
                party.getStatus().name(),
                party.getEmail(),
                party.getPhone(),
                null,
                null,
                null,
                legalEntity.getLegalName(),
                legalEntity.getTradeName()
        );
    }
}
