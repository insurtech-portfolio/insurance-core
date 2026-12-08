package com.insurtech.insurancecore.customer.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "party")
public class Party {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "party_type", nullable = false, length = 20)
    private PartyType partyType;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 30)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private PartyStatus status;

    @Column(name = "street", length = 150)
    private String street;

    @Column(name = "street_number", length = 20)
    private String streetNumber;

    @Column(name = "floor", length = 20)
    private String floor;

    @Column(name = "apartment", length = 20)
    private String apartment;

    @Column(name = "postal_code", length = 20)
    private String postalCode;

    @Column(name = "locality", length = 100)
    private String locality;

    @Column(name = "province", length = 100)
    private String province;

    @Column(name = "country_code", length = 2)
    private String countryCode;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Party() {
    }

    public static Party create(
            PartyType partyType,
            String email,
            String phone
    ) {
        Party party = new Party();

        party.id = UUID.randomUUID();
        party.partyType = partyType;
        party.email = email;
        party.phone = phone;
        party.status = PartyStatus.ACTIVE;

        return party;
    }

    @PrePersist
    protected void onCreate() {
        OffsetDateTime now = OffsetDateTime.now();

        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    public PartyType getPartyType() {
        return partyType;
    }

    public UUID getId() {
        return id;
    }

    public PartyStatus getStatus() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
