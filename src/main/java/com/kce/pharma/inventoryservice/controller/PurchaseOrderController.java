package com.kce.pharma.inventoryservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.kce.pharma.inventoryservice.entity.PurchaseOrder;
import com.kce.pharma.inventoryservice.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderService service;
    

    public PurchaseOrderController(PurchaseOrderService service) {
		super();
		this.service = service;
	}
    @PostMapping
    public PurchaseOrder createOrder(@RequestBody PurchaseOrder order) {
       
        if (order.getStatus() == null) {
            order.setStatus("PENDING");
        }
        return service.create(order); 
    }

	@GetMapping
    public List<PurchaseOrder> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}/mark-paid")
    public ResponseEntity<String> markPaid(@PathVariable String id) {
        service.markAsPaid(id);
        return ResponseEntity.ok("Purchase order marked as PAID");
    }
}
