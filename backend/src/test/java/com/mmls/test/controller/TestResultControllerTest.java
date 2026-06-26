package com.mmls.test.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mmls.defecttype.entity.DefectSeverity;
import com.mmls.defecttype.entity.DefectType;
import com.mmls.defecttype.repository.DefectTypeRepository;
import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.module.entity.Module;
import com.mmls.module.repository.ModuleRepository;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import com.mmls.test.dto.TestResultCreateRequest;
import com.mmls.test.dto.TestResultUpdateRequest;
import com.mmls.test.entity.MeasurementUnit;
import com.mmls.test.entity.TestResultStatus;
import com.mmls.test.repository.TestResultRepository;
import com.mmls.testtype.entity.TestType;
import com.mmls.testtype.repository.TestTypeRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TestResultControllerTest {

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

    @Autowired
    private TestTypeRepository testTypeRepository;

    @Autowired
    private DefectTypeRepository defectTypeRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    private Module module;
    private TestType testType;
    private DefectType defectType;

    @BeforeEach
    void setUp() {
        cleanUp();

        Product product = productRepository.save(Product.builder()
                .productCode("DDR5-32G-6400-TEST")
                .name("DDR5 Gaming 32GB")
                .memoryType("DDR5")
                .capacityGb(32)
                .speedMhz(6400)
                .build());

        ProductionLot productionLot = productionLotRepository.save(ProductionLot.builder()
                .lotNumber("LOT240701-TEST")
                .product(product)
                .quantity(500)
                .productionDate(LocalDate.of(2024, 7, 1))
                .build());

        module = moduleRepository.save(Module.builder()
                .serialNumber("SN-DDR5-LOT240701-TEST-0001")
                .productionLot(productionLot)
                .build());

        testType = testTypeRepository.save(TestType.builder()
                .name("Thermal")
                .description("Thermal validation")
                .build());

        defectType = defectTypeRepository.save(DefectType.builder()
                .name("Thermal Error")
                .severity(DefectSeverity.HIGH)
                .description("Thermal threshold failure")
                .build());
    }

    @AfterEach
    void tearDown() {
        cleanUp();
    }

    @Test
    void testResultCrudApisWork() throws Exception {
        TestResultCreateRequest createRequest = new TestResultCreateRequest(
                module.getId(),
                testType.getId(),
                null,
                new BigDecimal("1.245"),
                new BigDecimal("1.200"),
                MeasurementUnit.VOLT,
                TestResultStatus.PASS,
                LocalDateTime.of(2024, 7, 1, 10, 30)
        );

        String createdJson = mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.moduleId").value(module.getId()))
                .andExpect(jsonPath("$.serialNumber").value("SN-DDR5-LOT240701-TEST-0001"))
                .andExpect(jsonPath("$.testTypeId").value(testType.getId()))
                .andExpect(jsonPath("$.testTypeName").value("Thermal"))
                .andExpect(jsonPath("$.defectTypeId").doesNotExist())
                .andExpect(jsonPath("$.defectTypeName").doesNotExist())
                .andExpect(jsonPath("$.unit").value("VOLT"))
                .andExpect(jsonPath("$.result").value("PASS"))
                .andExpect(jsonPath("$.testedAt").value("2024-07-01T10:30:00"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long testResultId = objectMapper.readTree(createdJson).get("id").asLong();

        mockMvc.perform(get("/api/v1/modules/{id}", module.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PASS"));

        mockMvc.perform(get("/api/v1/tests"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(testResultId));

        mockMvc.perform(get("/api/v1/tests/{id}", testResultId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testResultId))
                .andExpect(jsonPath("$.measuredValue").value(1.245));

        mockMvc.perform(get("/api/v1/modules/{id}/tests", module.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(testResultId));

        TestResultUpdateRequest updateRequest = new TestResultUpdateRequest(
                null,
                null,
                defectType.getId(),
                new BigDecimal("1.355"),
                null,
                null,
                TestResultStatus.FAIL,
                null
        );

        mockMvc.perform(patch("/api/v1/tests/{id}", testResultId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.measuredValue").value(1.355))
                .andExpect(jsonPath("$.result").value("FAIL"))
                .andExpect(jsonPath("$.defectTypeId").value(defectType.getId()))
                .andExpect(jsonPath("$.defectTypeName").value("Thermal Error"));

        mockMvc.perform(get("/api/v1/modules/{id}", module.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FAIL"));

        mockMvc.perform(patch("/api/v1/tests/{id}", testResultId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new TestResultUpdateRequest(
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                TestResultStatus.PASS,
                                null
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value("PASS"))
                .andExpect(jsonPath("$.defectTypeId").doesNotExist());

        mockMvc.perform(get("/api/v1/modules/{id}", module.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PASS"));

        mockMvc.perform(delete("/api/v1/tests/{id}", testResultId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/tests/{id}", testResultId))
                .andExpect(status().isNotFound());
    }

    @Test
    void createTestResultValidationWorks() throws Exception {
        TestResultCreateRequest request = new TestResultCreateRequest(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );

        mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void createPassTestResultRejectsDefectType() throws Exception {
        TestResultCreateRequest request = new TestResultCreateRequest(
                module.getId(),
                testType.getId(),
                defectType.getId(),
                new BigDecimal("1.200"),
                new BigDecimal("1.200"),
                MeasurementUnit.VOLT,
                TestResultStatus.PASS,
                LocalDateTime.of(2024, 7, 1, 10, 30)
        );

        mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("PASS test result cannot reference a defect type"));
    }

    @Test
    void createFailTestResultRequiresDefectType() throws Exception {
        TestResultCreateRequest request = new TestResultCreateRequest(
                module.getId(),
                testType.getId(),
                null,
                new BigDecimal("1.355"),
                new BigDecimal("1.200"),
                MeasurementUnit.VOLT,
                TestResultStatus.FAIL,
                LocalDateTime.of(2024, 7, 1, 10, 30)
        );

        mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("FAIL test result must reference a defect type"));
    }

    @Test
    void createTestResultReturnsNotFoundWhenModuleDoesNotExist() throws Exception {
        TestResultCreateRequest request = new TestResultCreateRequest(
                9999L,
                testType.getId(),
                null,
                new BigDecimal("1.200"),
                new BigDecimal("1.200"),
                MeasurementUnit.VOLT,
                TestResultStatus.PASS,
                LocalDateTime.of(2024, 7, 1, 10, 30)
        );

        mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Module not found: 9999"));
    }

    @Test
    void createFailTestResultWithDefectTypeWorksAndUpdatesModuleStatus() throws Exception {
        TestResultCreateRequest request = new TestResultCreateRequest(
                module.getId(),
                testType.getId(),
                defectType.getId(),
                new BigDecimal("1.355"),
                new BigDecimal("1.200"),
                MeasurementUnit.VOLT,
                TestResultStatus.FAIL,
                LocalDateTime.of(2024, 7, 1, 10, 30)
        );

        mockMvc.perform(post("/api/v1/tests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.result").value("FAIL"))
                .andExpect(jsonPath("$.defectTypeId").value(defectType.getId()))
                .andExpect(jsonPath("$.unit").value("VOLT"));

        mockMvc.perform(get("/api/v1/modules/{id}", module.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FAIL"));
    }

    @Test
    void getTestResultsByModuleReturnsNotFoundWhenModuleDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/v1/modules/{id}/tests", 9999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Module not found: 9999"));
    }

    private void cleanUp() {
        testResultRepository.deleteAll();
        moduleRepository.deleteAll();
        productionLotRepository.deleteAll();
        productRepository.deleteAll();
        testTypeRepository.deleteAll();
        defectTypeRepository.deleteAll();
    }
}
