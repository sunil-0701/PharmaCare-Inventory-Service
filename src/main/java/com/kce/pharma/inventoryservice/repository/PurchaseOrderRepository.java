package com.kce.pharma.inventoryservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.kce.pharma.inventoryservice.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends MongoRepository<PurchaseOrder, String> {
}
