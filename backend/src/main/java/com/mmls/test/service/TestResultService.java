package com.mmls.test.service;

import com.mmls.defecttype.entity.DefectType;
import com.mmls.defecttype.repository.DefectTypeRepository;
import com.mmls.defecttype.service.DefectTypeNotFoundException;
import com.mmls.module.entity.Module;
import com.mmls.module.repository.ModuleRepository;
import com.mmls.module.service.ModuleNotFoundException;
import com.mmls.test.dto.TestResultCreateRequest;
import com.mmls.test.dto.TestResultResponse;
import com.mmls.test.dto.TestResultUpdateRequest;
import com.mmls.test.entity.TestResult;
import com.mmls.test.entity.TestResultStatus;
import com.mmls.test.repository.TestResultRepository;
import com.mmls.testtype.entity.TestType;
import com.mmls.testtype.repository.TestTypeRepository;
import com.mmls.testtype.service.TestTypeNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TestResultService {

    private final TestResultRepository testResultRepository;
    private final ModuleRepository moduleRepository;
    private final TestTypeRepository testTypeRepository;
    private final DefectTypeRepository defectTypeRepository;

    public List<TestResultResponse> findAll() {
        return testResultRepository.findAll().stream()
                .map(TestResultResponse::from)
                .toList();
    }

    public TestResultResponse findById(Long id) {
        return TestResultResponse.from(getTestResult(id));
    }

    public List<TestResultResponse> findByModuleId(Long moduleId) {
        ensureModuleExists(moduleId);
        return testResultRepository.findByModuleId(moduleId).stream()
                .map(TestResultResponse::from)
                .toList();
    }

    @Transactional
    public TestResultResponse create(TestResultCreateRequest request) {
        validateDefectRule(request.result(), request.defectTypeId());

        Module module = getModule(request.moduleId());
        TestType testType = getTestType(request.testTypeId());
        DefectType defectType = getDefectTypeOrNull(request.defectTypeId());
        TestResult testResult = request.result() == TestResultStatus.PASS
                ? TestResult.createPass(
                        module,
                        testType,
                        request.measuredValue(),
                        request.standardValue(),
                        request.unit(),
                        request.testedAt()
                )
                : TestResult.createFail(
                        module,
                        testType,
                        defectType,
                        request.measuredValue(),
                        request.standardValue(),
                        request.unit(),
                        request.testedAt()
                );

        updateModuleStatus(module, request.result());
        return TestResultResponse.from(testResultRepository.save(testResult));
    }

    @Transactional
    public TestResultResponse update(Long id, TestResultUpdateRequest request) {
        TestResult testResult = getTestResult(id);
        TestResultStatus result = request.result() == null ? testResult.getResult() : request.result();
        Long defectTypeId = resolveDefectTypeId(testResult, request, result);

        validateDefectRule(result, defectTypeId);

        Module module = request.moduleId() == null ? null : getModule(request.moduleId());
        TestType testType = request.testTypeId() == null ? null : getTestType(request.testTypeId());
        DefectType defectType = getDefectTypeOrNull(defectTypeId);

        if (result == TestResultStatus.PASS) {
            testResult.updatePass(
                    module,
                    testType,
                    request.measuredValue(),
                    request.standardValue(),
                    request.unit(),
                    request.testedAt()
            );
        } else {
            testResult.updateFail(
                    module,
                    testType,
                    defectType,
                    request.measuredValue(),
                    request.standardValue(),
                    request.unit(),
                    request.testedAt()
            );
        }

        updateModuleStatus(testResult.getModule(), result);
        return TestResultResponse.from(testResult);
    }

    @Transactional
    public void delete(Long id) {
        TestResult testResult = getTestResult(id);
        testResultRepository.delete(testResult);
    }

    private Long resolveDefectTypeId(TestResult testResult, TestResultUpdateRequest request, TestResultStatus result) {
        if (request.result() == TestResultStatus.PASS) {
            return null;
        }
        if (request.defectTypeId() != null) {
            return request.defectTypeId();
        }
        return testResult.getDefectType() == null ? null : testResult.getDefectType().getId();
    }

    private void validateDefectRule(TestResultStatus result, Long defectTypeId) {
        if (result == TestResultStatus.PASS && defectTypeId != null) {
            throw new TestResultValidationException("PASS test result cannot reference a defect type");
        }
        if (result == TestResultStatus.FAIL && defectTypeId == null) {
            throw new TestResultValidationException("FAIL test result must reference a defect type");
        }
    }

    private void updateModuleStatus(Module module, TestResultStatus result) {
        if (result == TestResultStatus.PASS) {
            module.markPass();
        } else {
            module.markFail();
        }
    }

    private TestResult getTestResult(Long id) {
        return testResultRepository.findById(id)
                .orElseThrow(() -> new TestResultNotFoundException(id));
    }

    private Module getModule(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new ModuleNotFoundException(id));
    }

    private void ensureModuleExists(Long id) {
        if (!moduleRepository.existsById(id)) {
            throw new ModuleNotFoundException(id);
        }
    }

    private TestType getTestType(Long id) {
        return testTypeRepository.findById(id)
                .orElseThrow(() -> new TestTypeNotFoundException(id));
    }

    private DefectType getDefectTypeOrNull(Long id) {
        if (id == null) {
            return null;
        }
        return defectTypeRepository.findById(id)
                .orElseThrow(() -> new DefectTypeNotFoundException(id));
    }
}
