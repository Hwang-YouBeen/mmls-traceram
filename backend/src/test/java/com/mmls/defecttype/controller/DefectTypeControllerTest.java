package com.mmls.defecttype.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mmls.defecttype.dto.DefectTypeCreateRequest;
import com.mmls.defecttype.dto.DefectTypeUpdateRequest;
import com.mmls.defecttype.entity.DefectSeverity;
import com.mmls.defecttype.repository.DefectTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DefectTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DefectTypeRepository defectTypeRepository;

    @BeforeEach
    void setUp() {
        defectTypeRepository.deleteAll();
    }

    @Test
    void defectTypeCrudApisWork() throws Exception {
        DefectTypeCreateRequest createRequest = new DefectTypeCreateRequest(
                "Thermal Error",
                DefectSeverity.HIGH,
                "Thermal threshold failure"
        );

        String createdJson = mockMvc.perform(post("/api/v1/defect-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Thermal Error"))
                .andExpect(jsonPath("$.severity").value("HIGH"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long defectTypeId = objectMapper.readTree(createdJson).get("id").asLong();

        mockMvc.perform(get("/api/v1/defect-types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(defectTypeId));

        mockMvc.perform(get("/api/v1/defect-types/{id}", defectTypeId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Thermal threshold failure"));

        DefectTypeUpdateRequest updateRequest = new DefectTypeUpdateRequest(
                "Thermal Warning",
                DefectSeverity.MEDIUM,
                null
        );

        mockMvc.perform(patch("/api/v1/defect-types/{id}", defectTypeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Thermal Warning"))
                .andExpect(jsonPath("$.severity").value("MEDIUM"));

        mockMvc.perform(delete("/api/v1/defect-types/{id}", defectTypeId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/defect-types/{id}", defectTypeId))
                .andExpect(status().isNotFound());
    }

    @Test
    void createDefectTypeValidationWorks() throws Exception {
        DefectTypeCreateRequest request = new DefectTypeCreateRequest("", null, "description");

        mockMvc.perform(post("/api/v1/defect-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void updateDefectTypeRejectsBlankNameWhenProvided() throws Exception {
        DefectTypeCreateRequest createRequest = new DefectTypeCreateRequest(
                "Read Error",
                DefectSeverity.HIGH,
                "Read validation failure"
        );

        String createdJson = mockMvc.perform(post("/api/v1/defect-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long defectTypeId = objectMapper.readTree(createdJson).get("id").asLong();
        DefectTypeUpdateRequest updateRequest = new DefectTypeUpdateRequest("", null, null);

        mockMvc.perform(patch("/api/v1/defect-types/{id}", defectTypeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }
}
