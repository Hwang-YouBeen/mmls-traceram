package com.mmls.dashboard.controller;

import com.mmls.defecttype.entity.DefectSeverity;
import com.mmls.defecttype.entity.DefectType;
import com.mmls.defecttype.repository.DefectTypeRepository;
import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.entity.ProductionLotStatus;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.module.entity.Module;
import com.mmls.module.repository.ModuleRepository;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import com.mmls.test.entity.MeasurementUnit;
import com.mmls.test.entity.TestResult;
import com.mmls.test.repository.TestResultRepository;
import com.mmls.testtype.entity.TestType;
import com.mmls.testtype.repository.TestTypeRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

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

    @BeforeEach
    void setUp() {
        cleanUp();

        Product product = productRepository.save(Product.builder()
                .productCode("DDR5-DASHBOARD")
                .name("DDR5 Dashboard 32GB")
                .memoryType("DDR5")
                .capacityGb(32)
                .speedMhz(6400)
                .build());

        ProductionLot runningLot = ProductionLot.builder()
                .lotNumber("LOT-DASHBOARD-RUNNING")
                .product(product)
                .quantity(100)
                .productionDate(LocalDate.now())
                .build();
        runningLot.update(null, null, null, null, ProductionLotStatus.IN_PROGRESS);
        runningLot = productionLotRepository.save(runningLot);

        ProductionLot completedLot = ProductionLot.builder()
                .lotNumber("LOT-DASHBOARD-COMPLETED")
                .product(product)
                .quantity(50)
                .productionDate(LocalDate.now())
                .build();
        completedLot.update(null, null, null, null, ProductionLotStatus.COMPLETED);
        completedLot = productionLotRepository.save(completedLot);

        Module moduleOne = moduleRepository.save(Module.builder()
                .serialNumber("SN-DASHBOARD-0001")
                .productionLot(runningLot)
                .build());
        Module moduleTwo = moduleRepository.save(Module.builder()
                .serialNumber("SN-DASHBOARD-0002")
                .productionLot(completedLot)
                .build());

        TestType thermal = testTypeRepository.save(TestType.builder()
                .name("Thermal Dashboard")
                .description("Thermal validation")
                .build());
        TestType speed = testTypeRepository.save(TestType.builder()
                .name("Speed Dashboard")
                .description("Speed validation")
                .build());

        DefectType thermalError = defectTypeRepository.save(DefectType.builder()
                .name("Thermal Dashboard Error")
                .severity(DefectSeverity.HIGH)
                .description("Thermal failure")
                .build());
        DefectType speedError = defectTypeRepository.save(DefectType.builder()
                .name("Speed Dashboard Error")
                .severity(DefectSeverity.MEDIUM)
                .description("Speed failure")
                .build());

        LocalDateTime now = LocalDateTime.now();
        testResultRepository.save(TestResult.createPass(
                moduleOne,
                thermal,
                new BigDecimal("1.100"),
                new BigDecimal("1.000"),
                MeasurementUnit.VOLT,
                now.minusMinutes(30)
        ));
        testResultRepository.save(TestResult.createFail(
                moduleOne,
                thermal,
                thermalError,
                new BigDecimal("95.000"),
                new BigDecimal("85.000"),
                MeasurementUnit.CELSIUS,
                now.minusMinutes(20)
        ));
        testResultRepository.save(TestResult.createFail(
                moduleTwo,
                speed,
                speedError,
                new BigDecimal("5800.000"),
                new BigDecimal("6400.000"),
                MeasurementUnit.MHZ,
                now.minusMinutes(10)
        ));
        testResultRepository.save(TestResult.createFail(
                moduleTwo,
                thermal,
                thermalError,
                new BigDecimal("99.000"),
                new BigDecimal("85.000"),
                MeasurementUnit.CELSIUS,
                now.minusMinutes(5)
        ));
    }

    @AfterEach
    void tearDown() {
        cleanUp();
    }

    @Test
    void getDashboardSummaryReturnsKpis() throws Exception {
        mockMvc.perform(get("/api/v1/dashboard/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.todayProduction").value(150))
                .andExpect(jsonPath("$.todayYield").value(25.00))
                .andExpect(jsonPath("$.currentDefectRate").value(75.00))
                .andExpect(jsonPath("$.runningLotCount").value(1));
    }

    @Test
    void getTopDefectsReturnsTopFiveDefects() throws Exception {
        mockMvc.perform(get("/api/v1/dashboard/top-defects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].defectName").value("Thermal Dashboard Error"))
                .andExpect(jsonPath("$[0].count").value(2))
                .andExpect(jsonPath("$[1].defectName").value("Speed Dashboard Error"))
                .andExpect(jsonPath("$[1].count").value(1));
    }

    @Test
    void getRecentFailTestsReturnsLatestFailTests() throws Exception {
        mockMvc.perform(get("/api/v1/dashboard/recent-fails"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].serialNumber").value("SN-DASHBOARD-0002"))
                .andExpect(jsonPath("$[0].lotNumber").value("LOT-DASHBOARD-COMPLETED"))
                .andExpect(jsonPath("$[0].testType").value("Thermal Dashboard"))
                .andExpect(jsonPath("$[0].defectType").value("Thermal Dashboard Error"))
                .andExpect(jsonPath("$[0].testedAt").exists())
                .andExpect(jsonPath("$[1].serialNumber").value("SN-DASHBOARD-0002"))
                .andExpect(jsonPath("$[1].testType").value("Speed Dashboard"))
                .andExpect(jsonPath("$[2].serialNumber").value("SN-DASHBOARD-0001"));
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
