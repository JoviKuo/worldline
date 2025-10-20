package com.worldline.interview;

import java.math.BigDecimal;

public class SteamEngine extends AbstractEngine {

    private FuelType fuelType;  // WOOD 或 COAL
    private BigDecimal fuelLevel = BigDecimal.ZERO;

    public void setFuelType(FuelType fuelType) {
        if (fuelType != FuelType.WOOD && fuelType != FuelType.COAL) {
            throw new IllegalArgumentException("Steam engine only supports WOOD or COAL");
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
        return 2;
    }

    @Override
    public BigDecimal getCostPerBatch() {
        return fuelType == FuelType.WOOD ? new BigDecimal("4.35") : new BigDecimal("5.65");
    }

    @Override
    public FuelType getFuelType() {
        return fuelType;
    }
}
