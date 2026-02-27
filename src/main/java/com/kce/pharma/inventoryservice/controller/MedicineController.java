package com.kce.pharma.inventoryservice.controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.kce.pharma.inventoryservice.service.MedicineService;

import com.kce.pharma.inventoryservice.dto.MedicineRequest;
import com.kce.pharma.inventoryservice.dto.MedicineResponse;
import com.kce.pharma.inventoryservice.dto.StockDeductionRequest;
import com.kce.pharma.inventoryservice.entity.Medicine;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
@CrossOrigin
public class MedicineController {

    private final MedicineService service;
    

    public MedicineController(MedicineService service) {
		super();
		this.service = service;
	}

	@GetMapping("/low-stock")
    public List<MedicineResponse> getLowStockMedicines() {
        return service.getLowStockMedicines();
    }

    @PostMapping("/deduct")
    public void deductStock(@RequestBody StockDeductionRequest request) {
        service.deductStock(request.getMedicineId(), request.getQuantity());
    }

    @GetMapping("/expiring-soon")
    public List<MedicineResponse> getExpiringSoonMedicines() {
        return service.getExpiringSoonMedicines();
    }

    @PostMapping
    public Medicine addMedicine(@RequestBody MedicineRequest request) {
        return service.addMedicine(request);
    }

    @GetMapping
    public List<MedicineResponse> getAllMedicines() {
        return service.getAllMedicines();
    }

    @DeleteMapping("/batch/{batchNo}")
    public void deleteMedicine(@PathVariable String batchNo) {
        service.deleteMedicineByBatch(batchNo);
    }

    @GetMapping("/{id}")
    public MedicineResponse getMedicineById(@PathVariable String id) {
        return service.getMedicineById(id);
    }
}

