package com.kce.pharma.inventoryservice.service;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import com.kce.pharma.inventoryservice.repository.SupplierRepository;
import com.kce.pharma.inventoryservice.dto.SupplierRequest;
import com.kce.pharma.inventoryservice.entity.Supplier;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository repository;
   public SupplierService(SupplierRepository repository) {
	   this.repository=repository;
   }
           
    public Supplier addSupplier(SupplierRequest request) {

        Supplier supplier = new Supplier();
        supplier.setName(request.getName());
        supplier.setAddress(request.getAddress());
        supplier.setPhone(request.getPhone());
        supplier.setEmail(request.getEmail());
        supplier.setMargin(request.getMargin());
        supplier.setStatus(request.getStatus());

        return repository.save(supplier);
    }
    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    public void deleteSupplier(String id) {
        repository.deleteById(id);
    }
}
