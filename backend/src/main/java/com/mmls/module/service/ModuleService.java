package com.mmls.module.service;

import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.lot.service.ProductionLotNotFoundException;
import com.mmls.module.dto.ModuleCreateRequest;
import com.mmls.module.dto.ModuleResponse;
import com.mmls.module.dto.ModuleUpdateRequest;
import com.mmls.module.entity.Module;
import com.mmls.module.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final ProductionLotRepository productionLotRepository;

    public List<ModuleResponse> findAll() {
        return moduleRepository.findAll().stream()
                .map(ModuleResponse::from)
                .toList();
    }

    public ModuleResponse findById(Long id) {
        return ModuleResponse.from(getModule(id));
    }

    @Transactional
    public ModuleResponse create(ModuleCreateRequest request) {
        ProductionLot productionLot = getProductionLot(request.productionLotId());
        Module module = Module.builder()
                .serialNumber(request.serialNumber())
                .productionLot(productionLot)
                .build();

        return ModuleResponse.from(moduleRepository.save(module));
    }

    @Transactional
    public ModuleResponse update(Long id, ModuleUpdateRequest request) {
        Module module = getModule(id);
        ProductionLot productionLot = request.productionLotId() == null
                ? null
                : getProductionLot(request.productionLotId());

        module.update(request.serialNumber(), productionLot, request.status());

        return ModuleResponse.from(module);
    }

    @Transactional
    public void delete(Long id) {
        Module module = getModule(id);
        moduleRepository.delete(module);
    }

    private Module getModule(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new ModuleNotFoundException(id));
    }

    private ProductionLot getProductionLot(Long id) {
        return productionLotRepository.findById(id)
                .orElseThrow(() -> new ProductionLotNotFoundException(id));
    }
}
