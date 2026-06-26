package com.mmls.lot.service;

public class ProductionLotNotFoundException extends RuntimeException {

    public ProductionLotNotFoundException(Long id) {
        super("Production LOT not found: " + id);
    }
}
