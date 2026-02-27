package com.kce.pharma.inventoryservice.controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.kce.pharma.inventoryservice.service.SupplierService;
import com.kce.pharma.inventoryservice.dto.SupplierRequest;
import com.kce.pharma.inventoryservice.entity.Supplier;


@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
@CrossOrigin
public class SupplierController {

    private final SupplierService service;
    
    
    public SupplierController(SupplierService service) {
    
    	this.service=service;
    }

    @PostMapping
    public Supplier addSupplier(@RequestBody SupplierRequest request) {
        return service.addSupplier(request);
    }
    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return service.getAllSuppliers();
    }

    @DeleteMapping("/{id}")
    public void deleteSupplier(@PathVariable String id) {
        service.deleteSupplier(id);
    }
}
