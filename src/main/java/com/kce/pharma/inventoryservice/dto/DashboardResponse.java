package com.kce.pharma.inventoryservice.dto;

public class DashboardResponse {

    private long totalMedicines;
    private long lowStock;
    private long expiringSoon;

    public DashboardResponse(long totalMedicines, long lowStock, long expiringSoon) {
        this.totalMedicines = totalMedicines;
        this.lowStock = lowStock;
        this.expiringSoon = expiringSoon;
    }

    public long getTotalMedicines() {
        return totalMedicines;
    }

    public long getLowStock() {
        return lowStock;
    }

    public long getExpiringSoon() {
        return expiringSoon;
    }
}
