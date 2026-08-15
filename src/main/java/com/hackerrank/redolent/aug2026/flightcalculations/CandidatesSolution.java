package com.hackerrank.redolent.aug2026.flightcalculations;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class CandidatesSolution {
    public BigDecimal calculateTotalFuelConsumption(BigDecimal fuelConsumptionRate, BigDecimal distance,
                                                    String scaleValue, String roundingModeValue) throws IOException {
        // Write your code here
        try {
            int scale = Integer.parseInt(scaleValue);
            RoundingMode mode = RoundingMode.valueOf(roundingModeValue);
            return fuelConsumptionRate.multiply(distance).setScale(scale, mode);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public BigDecimal calculateTotalFuelCost(BigDecimal totalFuelConsumption, BigDecimal fuelCostPerGallon,
                                             String scaleValue, String roundingModeValue) throws IOException {
        // Write your code here
        try {
            int scale = Integer.parseInt(scaleValue);
            RoundingMode mode = RoundingMode.valueOf(roundingModeValue);
            return totalFuelConsumption.multiply(fuelCostPerGallon).setScale(scale, mode);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public BigDecimal calculateAverageFuelEfficiency(BigDecimal distance, BigDecimal totalFuelConsumption,
                                                     String scaleValue, String roundingModeValue) throws IOException {
        // Write your code here
        try {
            int scale = Integer.parseInt(scaleValue);
            RoundingMode mode = RoundingMode.valueOf(roundingModeValue);
            return distance.divide(totalFuelConsumption, scale, mode);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }
}