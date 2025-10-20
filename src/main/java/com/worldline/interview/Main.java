package com.worldline.interview;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        // 內燃機 PETROL
        InternalCombustionEngine combustion = new InternalCombustionEngine();
        combustion.setFuelType(FuelType.PETROL);
        combustion.addFuel(new BigDecimal("10"));
        WidgetMachine machine1 = new WidgetMachine(combustion);
        System.out.println("Combustion(PETROL) cost: " + machine1.produceWidgets(20));

        // 蒸氣引擎 WOOD
        SteamEngine steamWood = new SteamEngine();
        steamWood.setFuelType(FuelType.WOOD);
        steamWood.addFuel(new BigDecimal("10"));
        WidgetMachine machine2 = new WidgetMachine(steamWood);
        System.out.println("Steam(WOOD) cost: " + machine2.produceWidgets(5));

        // 蒸氣引擎 COAL
        SteamEngine steamCoal = new SteamEngine();
        steamCoal.setFuelType(FuelType.COAL);
        steamCoal.addFuel(new BigDecimal("10"));
        WidgetMachine machine3 = new WidgetMachine(steamCoal);
        System.out.println("Steam(COAL) cost: " + machine3.produceWidgets(5));
    }
}

