package com.kce.pharma.inventoryservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.kce.pharma.inventoryservice.entity.Supplier;

public interface SupplierRepository extends MongoRepository<Supplier, String> {
}
