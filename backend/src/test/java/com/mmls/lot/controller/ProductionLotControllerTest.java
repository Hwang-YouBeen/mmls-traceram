package com.mmls.lot.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mmls.lot.dto.ProductionLotCreateRequest;
import com.mmls.lot.dto.ProductionLotUpdateRequest;
import com.mmls.lot.entity.ProductionLotStatus;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ProductionLotControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductionLotRepository productionLotRepository;

    private Product product;

    @BeforeEach
    void setUp() {
        productionLotRepository.deleteAll();
        productRepository.deleteAll();
        product = productRepository.save(Product.builder()
                .productCode("DDR5-32G-6400-LOT")
                .name("DDR5 Gaming 32GB")
                .memoryType("DDR5")
                .capacityGb(32)
                .speedMhz(6400)
                .build());
    }

    @Test
    void productionLotCrudApisWork() throws Exception {
        ProductionLotCreateRequest createRequest = new ProductionLotCreateRequest(
                "LOT240701001",
                product.getId(),
                500,
                LocalDate.of(2024, 7, 1)
        );

        String createdJson = mockMvc.perform(post("/api/v1/lots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.lotNumber").value("LOT240701001"))
                .andExpect(jsonPath("$.productId").value(product.getId()))
                .andExpect(jsonPath("$.productName").value("DDR5 Gaming 32GB"))
                .andExpect(jsonPath("$.status").value("PLANNED"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long lotId = objectMapper.readTree(createdJson).get("id").asLong();

        mockMvc.perform(get("/api/v1/lots"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(lotId));

        mockMvc.perform(get("/api/v1/lots/{id}", lotId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lotNumber").value("LOT240701001"))
                .andExpect(jsonPath("$.productionDate").value("2024-07-01"));

        ProductionLotUpdateRequest updateRequest = new ProductionLotUpdateRequest(
                "LOT240701001-R1",
                null,
                450,
                null,
                null
        );

        mockMvc.perform(patch("/api/v1/lots/{id}", lotId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lotNumber").value("LOT240701001-R1"))
                .andExpect(jsonPath("$.quantity").value(450))
                .andExpect(jsonPath("$.productId").value(product.getId()));

        ProductionLotUpdateRequest statusUpdateRequest = new ProductionLotUpdateRequest(
                null,
                null,
                null,
                null,
                ProductionLotStatus.IN_PROGRESS
        );

        mockMvc.perform(patch("/api/v1/lots/{id}", lotId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(statusUpdateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));

        mockMvc.perform(delete("/api/v1/lots/{id}", lotId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/lots/{id}", lotId))
                .andExpect(status().isNotFound());
    }

    @Test
    void createProductionLotValidationWorks() throws Exception {
        ProductionLotCreateRequest request = new ProductionLotCreateRequest(
                "",
                null,
                0,
                null
        );

        mockMvc.perform(post("/api/v1/lots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void createProductionLotReturnsNotFoundWhenProductDoesNotExist() throws Exception {
        ProductionLotCreateRequest request = new ProductionLotCreateRequest(
                "LOT240701002",
                9999L,
                500,
                LocalDate.of(2024, 7, 1)
        );

        mockMvc.perform(post("/api/v1/lots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Product not found: 9999"));
    }
}
