package com.worldline.interview;

import java.math.BigDecimal;

public class InternalCombustionEngine extends AbstractEngine {

    private FuelType fuelType;   // PETROL 或 DIESEL
    private BigDecimal fuelLevel = BigDecimal.ZERO;


    public void setFuelType(FuelType fuelType) {
        if (fuelType != FuelType.PETROL && fuelType != FuelType.DIESEL) {
            throw new IllegalArgumentException("Internal combustion engine only supports PETROL or DIESEL");
        }
        this.fuelType = fuelType;
    }

    public void addFuel(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Fuel amount must be > 0");
        }
        this.fuelLevel = this.fuelLevel.add(amount);
    }

    @Override
    public void start() {
        if (fuelType == null) {
            throw new IllegalStateException("Engine must be initialized with a fuel type before first start");
        }
        if (fuelLevel.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalStateException("Engine must have fuel > 0 to start");
        }
        running = true;
    }

    @Override
    public int getBatchSize() {
        return 8;
    }

    @Override
    public BigDecimal getCostPerBatch() {
        if (fuelType == FuelType.PETROL) return new BigDecimal("9.00");
        else return new BigDecimal("12.00");  // DIESEL
    }

    @Override
    public FuelType getFuelType() {
        return fuelType;
    }
}

