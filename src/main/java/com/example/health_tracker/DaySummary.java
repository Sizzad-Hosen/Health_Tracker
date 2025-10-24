package com.example.health_tracker;

import java.util.List;

public class DaySummary {
    private double totalWater;
    private double totalSleep;
    private int totalSteps;

    public DaySummary(List<HealthEntry> entries) {
        for (HealthEntry e : entries) {
            totalWater += e.getWater();
            totalSleep += e.getSleep();
            totalSteps += e.getSteps();
        }
    }

    public double getTotalWater() { return totalWater; }
    public double getTotalSleep() { return totalSleep; }
    public int getTotalSteps() { return totalSteps; }

    public double getAverageWater(int days) { return totalWater / days; }
    public double getAverageSleep(int days) { return totalSleep / days; }
    public double getAverageSteps(int days) { return (double) totalSteps / days; }
}
