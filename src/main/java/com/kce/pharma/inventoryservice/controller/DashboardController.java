package com.kce.pharma.inventoryservice.controller;

import org.springframework.web.bind.annotation.*;
import com.kce.pharma.inventoryservice.service.DashboardService;
import com.kce.pharma.inventoryservice.dto.DashboardResponse;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public DashboardResponse getSummary() {
        return service.getSummary();
    }
}
