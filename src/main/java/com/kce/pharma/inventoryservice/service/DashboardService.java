package com.kce.pharma.inventoryservice.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import com.kce.pharma.inventoryservice.repository.MedicineRepository;
import com.kce.pharma.inventoryservice.dto.DashboardResponse;

@Service
public class DashboardService {

    private final MedicineRepository repository;

    public DashboardService(MedicineRepository repository) {
        this.repository = repository;
    }

    public DashboardResponse getSummary() {

        long total = repository.count();

        long lowStock = repository.countByQuantityLessThan(50);

        LocalDate ninetyDaysFromNow = LocalDate.now().plusDays(90);

        long expiringSoon = repository.countByExpiryDateBefore(ninetyDaysFromNow);

        return new DashboardResponse(total, lowStock, expiringSoon);
    }
}
