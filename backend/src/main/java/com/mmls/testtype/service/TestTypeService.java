package com.mmls.testtype.service;

import com.mmls.testtype.dto.TestTypeCreateRequest;
import com.mmls.testtype.dto.TestTypeResponse;
import com.mmls.testtype.dto.TestTypeUpdateRequest;
import com.mmls.testtype.entity.TestType;
import com.mmls.testtype.repository.TestTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TestTypeService {

    private final TestTypeRepository testTypeRepository;

    public List<TestTypeResponse> findAll() {
        return testTypeRepository.findAll().stream()
                .map(TestTypeResponse::from)
                .toList();
    }

    public TestTypeResponse findById(Long id) {
        return TestTypeResponse.from(getTestType(id));
    }

    @Transactional
    public TestTypeResponse create(TestTypeCreateRequest request) {
        TestType testType = TestType.builder()
                .name(request.name())
                .description(request.description())
                .build();

        return TestTypeResponse.from(testTypeRepository.save(testType));
    }

    @Transactional
    public TestTypeResponse update(Long id, TestTypeUpdateRequest request) {
        TestType testType = getTestType(id);
        testType.update(request.name(), request.description());
        return TestTypeResponse.from(testType);
    }

    @Transactional
    public void delete(Long id) {
        TestType testType = getTestType(id);
        testTypeRepository.delete(testType);
    }

    private TestType getTestType(Long id) {
        return testTypeRepository.findById(id)
                .orElseThrow(() -> new TestTypeNotFoundException(id));
    }
}
