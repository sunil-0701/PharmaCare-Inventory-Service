package com.kce.pharma.inventoryservice.dto;

import lombok.Data;
import java.time.LocalDate;
 

@Data
public class PurchaseOrderRequest {

    private String poNumber;
    private String supplierId;
private String items;
    
    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }
    
    public String getPoNumber() {
		return poNumber;
	}
	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}
	public String getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}
	public LocalDate getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
	public LocalDate getEta() {
		return eta;
	}
	public void setEta(LocalDate eta) {
		this.eta = eta;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	private LocalDate orderDate;
    private LocalDate eta;
    private Double totalAmount;
    private String status;
}
