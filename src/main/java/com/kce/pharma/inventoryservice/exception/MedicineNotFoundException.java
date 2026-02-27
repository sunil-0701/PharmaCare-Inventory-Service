package com.kce.pharma.inventoryservice.exception;



public class MedicineNotFoundException extends RuntimeException {

    public MedicineNotFoundException(String message) {
        super(message);
    }
}

