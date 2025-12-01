package com.alvaro.dfa.models;

import java.util.List;

public class CropCondition {
    public String name;
    double minTemp, maxTemp;
    double minRainfall, maxRainfall;
    double minPh, maxPh;
    double minHumidity, maxHumidity;
    double minAltitude, maxAltitude;
    List<String> soilTypes;

    public CropCondition(String name, double minTemp, double maxTemp, double minRainfall, double maxRainfall,
                         double minPh, double maxPh, double minHumidity, double maxHumidity,
                         double minAltitude, double maxAltitude, List<String> soilTypes) {
        this.name = name;
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
        this.minRainfall = minRainfall;
        this.maxRainfall = maxRainfall;
        this.minPh = minPh;
        this.maxPh = maxPh;
        this.minHumidity = minHumidity;
        this.maxHumidity = maxHumidity;
        this.minAltitude = minAltitude;
        this.maxAltitude = maxAltitude;
        this.soilTypes = soilTypes;
    }

    public int getMatchScore(double temp, double rainfall, double ph, double humidity, double altitude, String soilType) {
        double score = 0;
        int total = 0;

        // Temperature (weight: 20%)
        if (temp >= minTemp && temp <= maxTemp) {
            score += 20;
        } else {
            double diff = Math.min(Math.abs(temp - minTemp), Math.abs(temp - maxTemp));
            score += Math.max(0, 20 - (diff * 2)); // penalty
        }
        total += 20;

        // Rainfall (weight: 20%)
        if (rainfall >= minRainfall && rainfall <= maxRainfall) {
            score += 20;
        } else {
            double diff = Math.min(Math.abs(rainfall - minRainfall), Math.abs(rainfall - maxRainfall));
            score += Math.max(0, 20 - (diff / 50)); // penalty
        }
        total += 20;

        // pH (weight: 15%)
        if (ph >= minPh && ph <= maxPh) {
            score += 15;
        } else {
            double diff = Math.min(Math.abs(ph - minPh), Math.abs(ph - maxPh));
            score += Math.max(0, 15 - (diff * 5));
        }
        total += 15;

        // Humidity (weight: 15%)
        if (humidity >= minHumidity && humidity <= maxHumidity) {
            score += 15;
        } else {
            double diff = Math.min(Math.abs(humidity - minHumidity), Math.abs(humidity - maxHumidity));
            score += Math.max(0, 15 - (diff));
        }
        total += 15;

        // Altitude (weight: 20%)
        if (altitude >= minAltitude && altitude <= maxAltitude) {
            score += 20;
        } else {
            double diff = Math.min(Math.abs(altitude - minAltitude), Math.abs(altitude - maxAltitude));
            score += Math.max(0, 20 - (diff / 100));
        }
        total += 20;

        // Soil Type (weight: 10%)
        if (soilTypes.contains(soilType)) {
            score += 10;
        }
        total += 10;

        // Normalize score to be between 1–100
        int finalScore = (int) Math.round(score);
        return Math.max(1, Math.min(finalScore, 100));
    }
}
