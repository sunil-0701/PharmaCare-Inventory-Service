package com.kce.pharma.inventoryservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import com.kce.pharma.inventoryservice.repository.*;
import com.kce.pharma.inventoryservice.dto.PurchaseOrderRequest;
import com.kce.pharma.inventoryservice.entity.PurchaseOrder;

@Service
@RequiredArgsConstructor
public class PurchaseOrderService {

    private final PurchaseOrderRepository repository;
    private final SupplierRepository supplierRepository;
     
    public PurchaseOrderService(PurchaseOrderRepository repository, SupplierRepository supplierRepository) {
		super();
		this.repository = repository;
		this.supplierRepository = supplierRepository;
	}

	public List<PurchaseOrder> getAll() {
        return repository.findAll();
    }
	public PurchaseOrder create(PurchaseOrder order) {

	    if (order.getStatus() == null) {
	        order.setStatus("PENDING");
	    }

	    if (order.getOrderDate() == null) {
	        order.setOrderDate(java.time.LocalDate.now());
	    }

	    return repository.save(order);
	}

    public PurchaseOrder createPO(PurchaseOrderRequest request) {
        PurchaseOrder po = new PurchaseOrder();
        po.setPoNumber(request.getPoNumber());
        po.setSupplierId(request.getSupplierId());
        po.setItems(request.getItems());
        po.setOrderDate(request.getOrderDate());
        po.setEta(request.getEta());
        po.setTotalAmount(request.getTotalAmount());
        po.setStatus("PENDING"); // Force default status
        return repository.save(po);
    }

    // ✅ NEW METHOD
    public void markAsPaid(String id) {

        PurchaseOrder order = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Purchase order not found with id: " + id));

        if (!"PENDING".equalsIgnoreCase(order.getStatus())) {
            throw new RuntimeException("Only PENDING orders can be marked as PAID");
        }

        order.setStatus("PAID");

        repository.save(order);
    }
}
