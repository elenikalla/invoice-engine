package com.alfaveto.repository;

import com.alfaveto.model.MyDataTransmissionLogEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MyDataTransmissionLogRepository implements PanacheRepository<MyDataTransmissionLogEntity> {
}
