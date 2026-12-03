package com.insurtech.insurancecore.customer.repository;

import com.insurtech.insurancecore.customer.domain.Party;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PartyRepository extends JpaRepository<Party, UUID> {
}
