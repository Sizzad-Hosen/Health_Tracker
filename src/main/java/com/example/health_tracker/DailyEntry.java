package com.example.health_tracker;

import java.time.LocalDate;

public class DailyEntry {
    private LocalDate date;
    private double water;
    private double sleep;
    private int steps;
    private int bpSys;
    private int bpDia;
    private String dayType;
    private String notes;

    public DailyEntry(LocalDate date, double water, double sleep, int steps, int bpSys, int bpDia, String dayType, String notes) {
        this.date = date;
        this.water = water;
        this.sleep = sleep;
        this.steps = steps;
        this.bpSys = bpSys;
        this.bpDia = bpDia;
        this.dayType = dayType;
        this.notes = notes;
    }

    public LocalDate getDate() { return date; }
    public double getWater() { return water; }
    public double getSleep() { return sleep; }
    public int getSteps() { return steps; }
    public int getBpSys() { return bpSys; }
    public int getBpDia() { return bpDia; }
    public String getDayType() { return dayType; }
    public String getNotes() { return notes; }
    public String getBp() { return bpSys + "/" + bpDia; }
}
