package com.mmls.defecttype.service;

import com.mmls.defecttype.dto.DefectTypeCreateRequest;
import com.mmls.defecttype.dto.DefectTypeResponse;
import com.mmls.defecttype.dto.DefectTypeUpdateRequest;
import com.mmls.defecttype.entity.DefectType;
import com.mmls.defecttype.repository.DefectTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DefectTypeService {

    private final DefectTypeRepository defectTypeRepository;

    public List<DefectTypeResponse> findAll() {
        return defectTypeRepository.findAll().stream()
                .map(DefectTypeResponse::from)
                .toList();
    }

    public DefectTypeResponse findById(Long id) {
        return DefectTypeResponse.from(getDefectType(id));
    }

    @Transactional
    public DefectTypeResponse create(DefectTypeCreateRequest request) {
        DefectType defectType = DefectType.builder()
                .name(request.name())
                .severity(request.severity())
                .description(request.description())
                .build();

        return DefectTypeResponse.from(defectTypeRepository.save(defectType));
    }

    @Transactional
    public DefectTypeResponse update(Long id, DefectTypeUpdateRequest request) {
        DefectType defectType = getDefectType(id);
        defectType.update(request.name(), request.severity(), request.description());
        return DefectTypeResponse.from(defectType);
    }

    @Transactional
    public void delete(Long id) {
        DefectType defectType = getDefectType(id);
        defectTypeRepository.delete(defectType);
    }

    private DefectType getDefectType(Long id) {
        return defectTypeRepository.findById(id)
                .orElseThrow(() -> new DefectTypeNotFoundException(id));
    }
}
