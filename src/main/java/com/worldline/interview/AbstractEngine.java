package com.worldline.interview;

import java.math.BigDecimal;

public abstract class AbstractEngine implements Engine {
    protected boolean running = false;

    @Override
    public void start() {
        running = true;
    }

    @Override
    public void stop() {
        running = false;
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    @Override
    public abstract int getBatchSize();

    @Override
    public abstract BigDecimal getCostPerBatch();

    @Override
    public abstract FuelType getFuelType();
}


