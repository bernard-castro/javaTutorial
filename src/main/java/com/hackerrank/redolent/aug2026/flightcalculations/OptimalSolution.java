package com.hackerrank.redolent.aug2026.flightcalculations;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OptimalSolution {
    public BigDecimal calculateTotalFuelConsumption(BigDecimal fuelConsumptionRate, BigDecimal distance,
                                                    String scaleValue, String roundingModeValue) {
        BigDecimal totalFuelConsumption = distance.multiply(fuelConsumptionRate);
        int scale = Integer.parseInt(scaleValue);
        RoundingMode roundingMode = RoundingMode.valueOf(roundingModeValue);
        return totalFuelConsumption.setScale(scale, roundingMode);
    }

    public BigDecimal calculateTotalFuelCost(BigDecimal totalFuelConsumption, BigDecimal fuelCostPerGallon,
                                             String scaleValue, String roundingModeValue) {
        BigDecimal totalFuelCost = totalFuelConsumption.multiply(fuelCostPerGallon);
        int scale = Integer.parseInt(scaleValue);
        RoundingMode roundingMode = RoundingMode.valueOf(roundingModeValue);
        return totalFuelCost.setScale(scale, roundingMode);
    }

    public BigDecimal calculateAverageFuelEfficiency(BigDecimal distance, BigDecimal totalFuelConsumption,
                                                     String scaleValue, String roundingModeValue) {
        BigDecimal averageFuelEfficiency = distance.divide(totalFuelConsumption, Integer.parseInt(scaleValue),
                RoundingMode.valueOf(roundingModeValue));
        return averageFuelEfficiency;
    }
}
