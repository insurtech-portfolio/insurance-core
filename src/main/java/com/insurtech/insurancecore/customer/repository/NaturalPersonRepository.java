package com.insurtech.insurancecore.customer.repository;

import com.insurtech.insurancecore.customer.domain.NaturalPerson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NaturalPersonRepository
        extends JpaRepository<NaturalPerson, UUID> {
}
