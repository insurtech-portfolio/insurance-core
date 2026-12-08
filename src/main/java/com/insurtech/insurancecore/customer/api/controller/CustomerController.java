package com.insurtech.insurancecore.customer.api.controller;

import com.insurtech.insurancecore.customer.api.dto.request.CreateNaturalPersonRequest;
import com.insurtech.insurancecore.customer.api.dto.request.CreateLegalEntityRequest;
import com.insurtech.insurancecore.customer.api.dto.response.CustomerCreatedResponse;
import com.insurtech.insurancecore.customer.api.dto.response.LegalEntityResponse;
import com.insurtech.insurancecore.customer.api.dto.response.NaturalPersonResponse;
import com.insurtech.insurancecore.customer.service.CustomerService;
import com.insurtech.insurancecore.customer.service.model.CustomerDetails;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findCustomerById(@PathVariable UUID id) {
        CustomerDetails customer = customerService.findCustomerById(id);

        if ("NATURAL_PERSON".equals(customer.customerType())) {
            return ResponseEntity.ok(
                    new NaturalPersonResponse(
                            customer.id(),
                            customer.customerType(),
                            customer.status(),
                            customer.email(),
                            customer.phone(),
                            customer.firstName(),
                            customer.lastName(),
                            customer.birthDate()
                    )
            );
        }

        return ResponseEntity.ok(
                new LegalEntityResponse(
                        customer.id(),
                        customer.customerType(),
                        customer.status(),
                        customer.email(),
                        customer.phone(),
                        customer.legalName(),
                        customer.tradeName()
                )
        );
    }

    @PostMapping("/natural-persons")
    public ResponseEntity<CustomerCreatedResponse> createNaturalPerson(
            @Valid @RequestBody CreateNaturalPersonRequest request
    ) {
        UUID id = customerService.createNaturalPerson(
                request.email(),
                request.phone(),
                request.firstName(),
                request.lastName(),
                request.birthDate()
        );

        CustomerCreatedResponse response = new CustomerCreatedResponse(
                id,
                "NATURAL_PERSON"
        );

        return ResponseEntity
                .created(
                        ServletUriComponentsBuilder
                                .fromCurrentContextPath()
                                .path("/api/v1/customers/{id}")
                                .buildAndExpand(id)
                                .toUri()
                )
                .body(response);
    }

    @PostMapping("/legal-entities")
    public ResponseEntity<CustomerCreatedResponse> createLegalEntity(
            @Valid @RequestBody CreateLegalEntityRequest request
    ) {
        UUID id = customerService.createLegalEntity(
                request.email(),
                request.phone(),
                request.legalName(),
                request.tradeName()
        );

        CustomerCreatedResponse response = new CustomerCreatedResponse(
                id,
                "LEGAL_ENTITY"
        );

        return ResponseEntity
                .created(
                        ServletUriComponentsBuilder
                                .fromCurrentContextPath()
                                .path("/api/v1/customers/{id}")
                                .buildAndExpand(id)
                                .toUri()
                )
                .body(response);
    }
}
