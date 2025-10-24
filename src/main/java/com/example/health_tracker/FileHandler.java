package com.example.health_tracker;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.io.PrintWriter;

public class FileHandler {

    public static void saveEntries(List<HealthEntry> entries) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("health_data.txt"))) {
            out.writeObject(entries);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<HealthEntry> loadEntries() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("health_data.txt"))) {
            return (List<HealthEntry>) in.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    public static void exportCSV(List<HealthEntry> entries, String filename) {
        try (PrintWriter pw = new PrintWriter(filename)) {
            pw.println("Date,Water,L,Sleep,h,Steps,BP,Type,Notes");
            for (HealthEntry e : entries)
                pw.printf("%s,%.2f,%.2f,%d,%d/%d,%s,%s\n",
                        e.getDate(), e.getWater(), e.getSleep(), e.getSteps(), e.getBpSys(), e.getBpDia(), e.getDayType(), e.getNotes());
        } catch (Exception e) { e.printStackTrace(); }
    }
}
