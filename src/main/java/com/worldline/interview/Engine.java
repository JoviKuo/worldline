package com.worldline.interview;

import java.math.BigDecimal;

public interface Engine {
        void start();
        void stop();
        boolean isRunning();
        int getBatchSize();
        BigDecimal getCostPerBatch();
        FuelType getFuelType();
}

