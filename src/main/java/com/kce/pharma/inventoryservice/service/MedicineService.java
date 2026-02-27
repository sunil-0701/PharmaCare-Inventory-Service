package com.kce.pharma.inventoryservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.kce.pharma.inventoryservice.repository.MedicineRepository;
import com.kce.pharma.inventoryservice.repository.SupplierRepository;
import com.kce.pharma.inventoryservice.dto.MedicineRequest;
import com.kce.pharma.inventoryservice.dto.MedicineResponse;
import com.kce.pharma.inventoryservice.entity.Medicine;
import com.kce.pharma.inventoryservice.entity.Supplier;
import com.kce.pharma.inventoryservice.exception.InsufficientStockException;
import com.kce.pharma.inventoryservice.exception.MedicineNotFoundException;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicineService {

    private final MedicineRepository repository;
    private final SupplierRepository supplierRepository;

    public MedicineService(MedicineRepository repository,
                           SupplierRepository supplierRepository) {
        this.repository = repository;
        this.supplierRepository = supplierRepository;
    }

    public void deductStock(String medicineId, Integer quantity) {

        Medicine medicine = repository.findById(medicineId)
                .orElseThrow(() ->
                        new MedicineNotFoundException("Medicine not found with id: " + medicineId));

        if (medicine.getQuantity() < quantity) {
            throw new InsufficientStockException("Insufficient stock for medicine: " + medicine.getName());
        }

        medicine.setQuantity(medicine.getQuantity() - quantity);
        repository.save(medicine);
    }



    public Medicine addMedicine(MedicineRequest request) {

        supplierRepository.findById(request.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        Medicine medicine = new Medicine();
        medicine.setName(request.getName());
        medicine.setCategory(request.getCategory());
        medicine.setBatchNo(request.getBatchNo());
        medicine.setMfgDate(request.getMfgDate());
        medicine.setExpiryDate(request.getExpiryDate());
        medicine.setQuantity(request.getQuantity());
        medicine.setSupplierId(request.getSupplierId());
        medicine.setUnitPrice(request.getUnitPrice());

        return repository.save(medicine);
    }



    public List<MedicineResponse> getAllMedicines() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

   

    public List<MedicineResponse> getLowStockMedicines() {
        return repository.findByQuantityLessThan(50)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    public MedicineResponse getMedicineById(String id) {

        Medicine medicine = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        return mapToResponse(medicine);
    }

   

    public List<MedicineResponse> getExpiringSoonMedicines() {

        LocalDate ninetyDaysFromNow = LocalDate.now().plusDays(90);

        return repository.findByExpiryDateBefore(ninetyDaysFromNow)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

  
    public void deleteMedicineByBatch(String batchNo) {
        repository.deleteByBatchNo(batchNo);
    }

  

    private MedicineResponse mapToResponse(Medicine medicine) {

        Supplier supplier = supplierRepository
                .findById(medicine.getSupplierId())
                .orElse(null);

        MedicineResponse response = new MedicineResponse();
        response.setId(medicine.getId());
        response.setName(medicine.getName());
        response.setCategory(medicine.getCategory());
        response.setBatchNo(medicine.getBatchNo());
        response.setMfgDate(medicine.getMfgDate());
        response.setExpiryDate(medicine.getExpiryDate());
        response.setQuantity(medicine.getQuantity());
        response.setSupplierId(medicine.getSupplierId());
        response.setSupplierName(supplier != null ? supplier.getName() : "Unknown");
        response.setUnitPrice(medicine.getUnitPrice());

     
        if (medicine.getQuantity() < 50) {
            response.setStatus("LOW STOCK");
        } else if (medicine.getExpiryDate()
                .isBefore(LocalDate.now().plusDays(90))) {
            response.setStatus("NEAR EXPIRY");
        } else {
            response.setStatus("IN STOCK");
        }

        return response;
    }
}
