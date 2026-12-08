
package com.insurtech.insurancecore.customer.api.controller;

import tools.jackson.databind.ObjectMapper;
import com.insurtech.insurancecore.customer.api.dto.request.CreateNaturalPersonRequest;
import com.insurtech.insurancecore.customer.api.dto.request.CreateLegalEntityRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateNaturalPersonSuccessfully() throws Exception {
        CreateNaturalPersonRequest request = new CreateNaturalPersonRequest(
                "juan@example.com",
                "1122334455",
                "Juan",
                "Perez",
                LocalDate.of(1990, 5, 15)
        );

        mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.customerType").value("NATURAL_PERSON"))
                .andExpect(header().exists("Location"));
    }

    @Test
    void shouldCreateLegalEntitySuccessfully() throws Exception {
        CreateLegalEntityRequest request = new CreateLegalEntityRequest(
                "contacto@empresa.com",
                "1144556677",
                "Empresa de Prueba S.A.",
                "Empresa Prueba"
        );

        mockMvc.perform(post("/api/v1/customers/legal-entities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.customerType").value("LEGAL_ENTITY"))
                .andExpect(header().exists("Location"));
    }

    @Test
    void shouldFindNaturalPersonById() throws Exception {
        CreateNaturalPersonRequest request = new CreateNaturalPersonRequest(
                "maria@example.com",
                "1199887766",
                "Maria",
                "Gonzalez",
                LocalDate.of(1985, 8, 20)
        );

        String response = mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = objectMapper.readTree(response)
                .get("id")
                .asString();

        mockMvc.perform(get("/api/v1/customers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.customerType").value("NATURAL_PERSON"))
                .andExpect(jsonPath("$.firstName").value("Maria"))
                .andExpect(jsonPath("$.lastName").value("Gonzalez"))
                .andExpect(jsonPath("$.email").value("maria@example.com"));
    }

    @Test
    void shouldFindLegalEntityById() throws Exception {
        CreateLegalEntityRequest request = new CreateLegalEntityRequest(
                "info@empresa.com",
                "1144556677",
                "Empresa de Prueba S.A.",
                "Empresa Prueba"
        );

        String response = mockMvc.perform(post("/api/v1/customers/legal-entities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = objectMapper.readTree(response)
                .get("id")
                .asString();

        mockMvc.perform(get("/api/v1/customers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.customerType").value("LEGAL_ENTITY"))
                .andExpect(jsonPath("$.legalName").value("Empresa de Prueba S.A."))
                .andExpect(jsonPath("$.tradeName").value("Empresa Prueba"))
                .andExpect(jsonPath("$.email").value("info@empresa.com"));
    }

    @Test
    void shouldRejectNaturalPersonWithoutFirstName() throws Exception {
        CreateNaturalPersonRequest request = new CreateNaturalPersonRequest(
                "invalid@example.com",
                "1122334455",
                "",
                "Perez",
                LocalDate.of(1990, 5, 15)
        );

        mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.firstName").exists());
    }

    @Test
    void shouldReturnNotFoundWhenCustomerDoesNotExist() throws Exception {
        UUID nonExistentId = UUID.randomUUID();

        mockMvc.perform(get("/api/v1/customers/{id}", nonExistentId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Cliente no encontrado"));
    }

    @Test
    void shouldReturnBadRequestWhenCustomerIdIsInvalid() throws Exception {
        mockMvc.perform(get("/api/v1/customers/{id}", "invalid-uuid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Parámetro inválido"));
    }

    @Test
    void shouldRejectNaturalPersonWithInvalidEmail() throws Exception {
        CreateNaturalPersonRequest request = new CreateNaturalPersonRequest(
                "correo-invalido",
                "1122334455",
                "Carlos",
                "Lopez",
                LocalDate.of(1990, 5, 15)
        );

        mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").exists());
    }

    @Test
    void shouldRejectNaturalPersonWithFutureBirthDate() throws Exception {
        CreateNaturalPersonRequest request = new CreateNaturalPersonRequest(
                "carlos@example.com",
                "1122334455",
                "Carlos",
                "Lopez",
                LocalDate.now().plusDays(1)
        );

        mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.birthDate").exists());
    }

    @Test
    void shouldReturnBadRequestWhenJsonIsMalformed() throws Exception {
        String malformedJson = """
            {
                "email": "carlos@example.com",
                "firstName": "Carlos",
                "lastName":
            }
            """;

        mockMvc.perform(post("/api/v1/customers/natural-persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(malformedJson))
                .andExpect(status().isBadRequest());
    }
}