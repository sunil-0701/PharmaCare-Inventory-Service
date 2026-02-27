package com.kce.pharma.inventoryservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.kce.pharma.inventoryservice.entity.Medicine;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MedicineRepository extends MongoRepository<Medicine, String> {

    Optional<Medicine> findByBatchNo(String batchNo);

    void deleteByBatchNo(String batchNo);

    long countByQuantityLessThan(int quantity);

    long countByExpiryDateBefore(LocalDate date);

    List<Medicine> findByQuantityLessThan(int quantity);

    List<Medicine> findByExpiryDateBefore(LocalDate date);
}
