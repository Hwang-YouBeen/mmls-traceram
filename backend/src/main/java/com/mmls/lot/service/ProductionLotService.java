package com.mmls.lot.service;

import com.mmls.lot.dto.ProductionLotCreateRequest;
import com.mmls.lot.dto.ProductionLotResponse;
import com.mmls.lot.dto.ProductionLotUpdateRequest;
import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.repository.ProductionLotRepository;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import com.mmls.product.service.ProductNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductionLotService {

    private final ProductionLotRepository productionLotRepository;
    private final ProductRepository productRepository;

    public List<ProductionLotResponse> findAll() {
        return productionLotRepository.findAll().stream()
                .map(ProductionLotResponse::from)
                .toList();
    }

    public ProductionLotResponse findById(Long id) {
        return ProductionLotResponse.from(getProductionLot(id));
    }

    @Transactional
    public ProductionLotResponse create(ProductionLotCreateRequest request) {
        Product product = getProduct(request.productId());
        ProductionLot productionLot = ProductionLot.builder()
                .lotNumber(request.lotNumber())
                .product(product)
                .quantity(request.quantity())
                .productionDate(request.productionDate())
                .build();

        return ProductionLotResponse.from(productionLotRepository.save(productionLot));
    }

    @Transactional
    public ProductionLotResponse update(Long id, ProductionLotUpdateRequest request) {
        ProductionLot productionLot = getProductionLot(id);
        Product product = request.productId() == null ? null : getProduct(request.productId());
        productionLot.update(
                request.lotNumber(),
                product,
                request.quantity(),
                request.productionDate(),
                request.status()
        );

        return ProductionLotResponse.from(productionLot);
    }

    @Transactional
    public void delete(Long id) {
        ProductionLot productionLot = getProductionLot(id);
        productionLotRepository.delete(productionLot);
    }

    private ProductionLot getProductionLot(Long id) {
        return productionLotRepository.findById(id)
                .orElseThrow(() -> new ProductionLotNotFoundException(id));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
