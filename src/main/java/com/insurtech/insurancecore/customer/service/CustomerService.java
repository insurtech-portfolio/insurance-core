package com.insurtech.insurancecore.customer.service;

import com.insurtech.insurancecore.customer.domain.Party;
import com.insurtech.insurancecore.customer.domain.PartyType;
import com.insurtech.insurancecore.customer.domain.NaturalPerson;
import com.insurtech.insurancecore.customer.domain.LegalEntity;
import com.insurtech.insurancecore.customer.repository.PartyRepository;
import com.insurtech.insurancecore.customer.repository.NaturalPersonRepository;
import com.insurtech.insurancecore.customer.repository.LegalEntityRepository;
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
}
