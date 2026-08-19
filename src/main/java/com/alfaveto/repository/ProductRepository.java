package com.alfaveto.repository;

import com.alfaveto.model.ProductEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<ProductEntity> {

    // Custom finder method example
    public Optional<ProductEntity> findBySku(String sku) {
        return find("sku", sku).firstResultOptional();
    }
}