package com.mmls.product.service;

import com.mmls.product.dto.ProductCreateRequest;
import com.mmls.product.dto.ProductResponse;
import com.mmls.product.dto.ProductUpdateRequest;
import com.mmls.product.entity.Product;
import com.mmls.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse findById(Long id) {
        return ProductResponse.from(getProduct(id));
    }

    @Transactional
    public ProductResponse create(ProductCreateRequest request) {
        Product product = Product.builder()
                .productCode(request.productCode())
                .name(request.name())
                .memoryType(request.memoryType())
                .capacityGb(request.capacityGb())
                .speedMhz(request.speedMhz())
                .build();

        return ProductResponse.from(productRepository.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductUpdateRequest request) {
        Product product = getProduct(id);
        product.update(
                request.productCode(),
                request.name(),
                request.memoryType(),
                request.capacityGb(),
                request.speedMhz()
        );
        return ProductResponse.from(product);
    }

    @Transactional
    public void delete(Long id) {
        Product product = getProduct(id);
        productRepository.delete(product);
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
