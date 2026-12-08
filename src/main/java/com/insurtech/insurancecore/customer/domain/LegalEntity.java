package com.insurtech.insurancecore.customer.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "legal_entity")
public class LegalEntity {

    @Id
    @Column(name = "party_id")
    private UUID partyId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "party_id")
    private Party party;

    @Column(name = "legal_name", nullable = false, length = 150)
    private String legalName;

    @Column(name = "trade_name", length = 150)
    private String tradeName;

    protected LegalEntity() {
    }

    public static LegalEntity create(
            Party party,
            String legalName,
            String tradeName
    ) {
        if (party == null) {
            throw new IllegalArgumentException("Party cannot be null");
        }

        if (party.getPartyType() != PartyType.LEGAL_ENTITY) {
            throw new IllegalArgumentException(
                    "Party must have type LEGAL_ENTITY"
            );
        }

        LegalEntity legalEntity = new LegalEntity();

        legalEntity.party = party;
        legalEntity.legalName = legalName;
        legalEntity.tradeName = tradeName;

        return legalEntity;
    }

    public String getLegalName() {
        return legalName;
    }

    public String getTradeName() {
        return tradeName;
    }
}