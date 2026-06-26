package com.mmls.testtype.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mmls.testtype.dto.TestTypeCreateRequest;
import com.mmls.testtype.dto.TestTypeUpdateRequest;
import com.mmls.testtype.repository.TestTypeRepository;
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
class TestTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TestTypeRepository testTypeRepository;

    @BeforeEach
    void setUp() {
        testTypeRepository.deleteAll();
    }

    @Test
    void testTypeCrudApisWork() throws Exception {
        TestTypeCreateRequest createRequest = new TestTypeCreateRequest(
                "Thermal",
                "Thermal stress validation"
        );

        String createdJson = mockMvc.perform(post("/api/v1/test-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Thermal"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long testTypeId = objectMapper.readTree(createdJson).get("id").asLong();

        mockMvc.perform(get("/api/v1/test-types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(testTypeId));

        mockMvc.perform(get("/api/v1/test-types/{id}", testTypeId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Thermal stress validation"));

        TestTypeUpdateRequest updateRequest = new TestTypeUpdateRequest(
                "Thermal Aging",
                null
        );

        mockMvc.perform(patch("/api/v1/test-types/{id}", testTypeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Thermal Aging"));

        mockMvc.perform(delete("/api/v1/test-types/{id}", testTypeId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/test-types/{id}", testTypeId))
                .andExpect(status().isNotFound());
    }

    @Test
    void createTestTypeValidationWorks() throws Exception {
        TestTypeCreateRequest request = new TestTypeCreateRequest("", "description");

        mockMvc.perform(post("/api/v1/test-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void updateTestTypeRejectsBlankNameWhenProvided() throws Exception {
        TestTypeCreateRequest createRequest = new TestTypeCreateRequest("Speed", "Speed validation");

        String createdJson = mockMvc.perform(post("/api/v1/test-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long testTypeId = objectMapper.readTree(createdJson).get("id").asLong();
        TestTypeUpdateRequest updateRequest = new TestTypeUpdateRequest("", null);

        mockMvc.perform(patch("/api/v1/test-types/{id}", testTypeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }
}
