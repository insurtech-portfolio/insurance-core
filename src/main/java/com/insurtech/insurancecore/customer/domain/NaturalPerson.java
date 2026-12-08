
package com.insurtech.insurancecore.customer.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "natural_person")
public class NaturalPerson {

    @Id
    @Column(name = "party_id")
    private UUID partyId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "party_id")
    private Party party;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    protected NaturalPerson() {
    }

    public static NaturalPerson create(
            Party party,
            String firstName,
            String lastName,
            LocalDate birthDate
    ) {
        if (party == null) {
            throw new IllegalArgumentException("Party cannot be null");
        }

        if (party.getPartyType() != PartyType.NATURAL_PERSON) {
            throw new IllegalArgumentException(
                    "Party must have type NATURAL_PERSON"
            );
        }

        NaturalPerson naturalPerson = new NaturalPerson();

        naturalPerson.party = party;
        naturalPerson.firstName = firstName;
        naturalPerson.lastName = lastName;
        naturalPerson.birthDate = birthDate;

        return naturalPerson;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}

