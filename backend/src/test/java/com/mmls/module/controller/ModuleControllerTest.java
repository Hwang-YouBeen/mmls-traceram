package com.mmls.module.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.module.dto.ModuleCreateRequest;
import com.mmls.module.dto.ModuleUpdateRequest;
import com.mmls.module.entity.ModuleStatus;
import com.mmls.module.repository.ModuleRepository;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import org.junit.jupiter.api.AfterEach;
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
class ModuleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductionLotRepository productionLotRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    private ProductionLot productionLot;

    @BeforeEach
    void setUp() {
        moduleRepository.deleteAll();
        productionLotRepository.deleteAll();
        productRepository.deleteAll();

        Product product = productRepository.save(Product.builder()
                .productCode("DDR5-32G-6400-MOD")
                .name("DDR5 Gaming 32GB")
                .memoryType("DDR5")
                .capacityGb(32)
                .speedMhz(6400)
                .build());

        productionLot = productionLotRepository.save(ProductionLot.builder()
                .lotNumber("LOT240701-MOD")
                .product(product)
                .quantity(500)
                .productionDate(LocalDate.of(2024, 7, 1))
                .build());
    }

    @AfterEach
    void tearDown() {
        moduleRepository.deleteAll();
        productionLotRepository.deleteAll();
        productRepository.deleteAll();
    }

    @Test
    void moduleCrudApisWork() throws Exception {
        ModuleCreateRequest createRequest = new ModuleCreateRequest(
                "SN-DDR5-LOT240701-MOD-0001",
                productionLot.getId()
        );

        String createdJson = mockMvc.perform(post("/api/v1/modules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.serialNumber").value("SN-DDR5-LOT240701-MOD-0001"))
                .andExpect(jsonPath("$.productionLotId").value(productionLot.getId()))
                .andExpect(jsonPath("$.lotNumber").value("LOT240701-MOD"))
                .andExpect(jsonPath("$.status").value("CREATED"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long moduleId = objectMapper.readTree(createdJson).get("id").asLong();

        mockMvc.perform(get("/api/v1/modules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(moduleId));

        mockMvc.perform(get("/api/v1/modules/{id}", moduleId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serialNumber").value("SN-DDR5-LOT240701-MOD-0001"))
                .andExpect(jsonPath("$.productionLotId").value(productionLot.getId()));

        ModuleUpdateRequest updateRequest = new ModuleUpdateRequest(
                "SN-DDR5-LOT240701-MOD-0001-R1",
                null,
                ModuleStatus.FAIL
        );

        mockMvc.perform(patch("/api/v1/modules/{id}", moduleId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serialNumber").value("SN-DDR5-LOT240701-MOD-0001-R1"))
                .andExpect(jsonPath("$.status").value("FAIL"))
                .andExpect(jsonPath("$.productionLotId").value(productionLot.getId()));

        mockMvc.perform(delete("/api/v1/modules/{id}", moduleId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/modules/{id}", moduleId))
                .andExpect(status().isNotFound());
    }

    @Test
    void createModuleValidationWorks() throws Exception {
        ModuleCreateRequest request = new ModuleCreateRequest("", null);

        mockMvc.perform(post("/api/v1/modules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void createModuleReturnsNotFoundWhenProductionLotDoesNotExist() throws Exception {
        ModuleCreateRequest request = new ModuleCreateRequest(
                "SN-DDR5-LOT240701-MOD-0002",
                9999L
        );

        mockMvc.perform(post("/api/v1/modules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Production LOT not found: 9999"));
    }

    @Test
    void updateModuleRejectsBlankSerialNumberWhenProvided() throws Exception {
        String createdJson = mockMvc.perform(post("/api/v1/modules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ModuleCreateRequest(
                                "SN-DDR5-LOT240701-MOD-0003",
                                productionLot.getId()
                        ))))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long moduleId = objectMapper.readTree(createdJson).get("id").asLong();

        ModuleUpdateRequest request = new ModuleUpdateRequest("", null, null);

        mockMvc.perform(patch("/api/v1/modules/{id}", moduleId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }
}
