package com.alfaveto.repository;

import com.alfaveto.model.InvoiceEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InvoiceRepository implements PanacheRepository<InvoiceEntity> {
}