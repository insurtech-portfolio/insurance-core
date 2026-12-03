package com.insurtech.insurancecore.customer.repository;

import com.insurtech.insurancecore.customer.domain.LegalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LegalEntityRepository extends JpaRepository<LegalEntity, UUID> {
}
