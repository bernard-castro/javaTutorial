package com.hackerrank.redolent.aug2026.flightcalculations;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MyFlightCalculationsSolution {
    public BigDecimal calculateTotalFuelConsumption(BigDecimal fuelConsumptionRate, BigDecimal distance,
                                                    String scaleValue, String roundingModeValue) {
        int scaleInt = convertScaleToInt(scaleValue);
        RoundingMode roundingMode = convertRoundingMode(roundingModeValue);
        return fuelConsumptionRate.multiply(distance).setScale(scaleInt, roundingMode);
    }

    public BigDecimal calculateTotalFuelCost(BigDecimal totalFuelConsumption, BigDecimal fuelCostPerGallon,
                                             String scaleValue, String roundingModeValue) {
        int scaleInt = convertScaleToInt(scaleValue);
        RoundingMode roundingMode = convertRoundingMode(roundingModeValue);
        return totalFuelConsumption.multiply(fuelCostPerGallon).setScale(scaleInt, roundingMode);
    }

    public BigDecimal calculateAverageFuelEfficiency(BigDecimal distance, BigDecimal totalFuelConsumption,
                                                     String scaleValue, String roundingModeValue) {
        int scaleInt = convertScaleToInt(scaleValue);
        RoundingMode roundingMode = convertRoundingMode(roundingModeValue);
        return distance.divide(totalFuelConsumption).setScale(scaleInt, roundingMode);
    }

    private int convertScaleToInt(String scaleValue) {
        int scaleInt;
        try {
            scaleInt = Integer.parseInt(scaleValue);
            return scaleInt;
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }

    private RoundingMode convertRoundingMode(String roundingModeValue) {
        RoundingMode roundingMode;
        try {
            roundingMode = RoundingMode.valueOf(roundingModeValue);
            return roundingMode;
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }

    static void main(String[] args) {
        MyFlightCalculationsSolution myFlightCalculationsSolution = new MyFlightCalculationsSolution();
        BigDecimal distance = new BigDecimal("1500.75");
        BigDecimal fuelConsumptionRate = new BigDecimal("0.04");
        BigDecimal fuelCostPerGallon = new BigDecimal("3.29");
        String scaleValue = "2";
        String roundingModeValue = "HALF_UP";
        BigDecimal totalFuelConsumption = myFlightCalculationsSolution.calculateTotalFuelConsumption(
                fuelConsumptionRate, distance, scaleValue, roundingModeValue);
        System.out.println("Total Fuel Consumption: " + totalFuelConsumption);

        BigDecimal totalFuelCost = myFlightCalculationsSolution.calculateTotalFuelCost(totalFuelConsumption,
                fuelCostPerGallon, scaleValue, roundingModeValue);
        System.out.println("Total Fuel Cost: " + totalFuelCost);

        BigDecimal averageFuelEfficiency = myFlightCalculationsSolution.calculateAverageFuelEfficiency(
                distance, totalFuelConsumption, scaleValue, roundingModeValue);
        System.out.println("Average Fuel Efficiency: " + averageFuelEfficiency);
    }

}
