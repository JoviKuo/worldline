package com.worldline.interview;

import java.math.BigDecimal;

public class WidgetMachine {
    private Engine engine;

    public WidgetMachine(Engine engine) {
        this.engine = engine;
    }

    public BigDecimal produceWidgets(int quantity) {

        engine.start();

        if (!engine.isRunning()) {
            throw new IllegalStateException("Engine failed to start");
        }

        int batchSize = engine.getBatchSize();
        BigDecimal costPerBatch = engine.getCostPerBatch();

        int batchCount = (int) Math.ceil((double) quantity / batchSize);
        BigDecimal cost = costPerBatch.multiply(BigDecimal.valueOf(batchCount));

        engine.stop();

        return cost.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

}

