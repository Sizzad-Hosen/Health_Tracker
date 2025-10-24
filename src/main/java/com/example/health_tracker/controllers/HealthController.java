package com.example.health_tracker.controllers;

import com.example.health_tracker.DailyEntry;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import java.time.LocalDate;

public class HealthController {

    @FXML private DatePicker datePicker;
    @FXML private TextField waterField;
    @FXML private TextField sleepField;
    @FXML private TextField stepsField;
    @FXML private TextField bpSysField;
    @FXML private TextField bpDiaField;
    @FXML private ChoiceBox<String> dayTypeChoice;
    @FXML private TextArea notesArea;
    @FXML private TableView<DailyEntry> tableView;
    @FXML private TableColumn<DailyEntry, LocalDate> colDate;
    @FXML private TableColumn<DailyEntry, Double> colWater;
    @FXML private TableColumn<DailyEntry, Double> colSleep;
    @FXML private TableColumn<DailyEntry, Integer> colSteps;
    @FXML private TableColumn<DailyEntry, String> colBP;
    @FXML private TableColumn<DailyEntry, String> colType;
    @FXML private TableColumn<DailyEntry, String> colNotes;
    @FXML private BarChart<String, Number> barChart;
    @FXML private PieChart pieChart;
    @FXML private TextArea suggestionsArea;

    private ObservableList<DailyEntry> entries = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        dayTypeChoice.setItems(FXCollections.observableArrayList("Normal", "Workout", "Sick"));

        // ✅ Corrected property bindings
        colDate.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getDate()));
        colWater.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getWater()).asObject());
        colSleep.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getSleep()).asObject());
        colSteps.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getSteps()).asObject());
        colBP.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getBp()));
        colType.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDayType()));
        colNotes.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNotes()));

        tableView.setItems(entries);
    }

    @FXML
    private void handleAddEntry() {
        try {
            LocalDate date = datePicker.getValue();
            double water = Double.parseDouble(waterField.getText());
            double sleep = Double.parseDouble(sleepField.getText());
            int steps = Integer.parseInt(stepsField.getText());
            int bpSys = Integer.parseInt(bpSysField.getText());
            int bpDia = Integer.parseInt(bpDiaField.getText());
            String dayType = dayTypeChoice.getValue();
            String notes = notesArea.getText();

            DailyEntry entry = new DailyEntry(date, water, sleep, steps, bpSys, bpDia, dayType, notes);
            entries.add(entry);

            updateCharts();
            clearInputFields();
        } catch (Exception e) {
            showAlert("Invalid input", "Please enter valid numbers for water, sleep, steps, and BP.");
        }
    }

    private void updateCharts() {
        // Bar Chart: Water per day
        barChart.getData().clear();
        XYChart.Series<String, Number> waterSeries = new XYChart.Series<>();
        waterSeries.setName("Water Intake");
        for (DailyEntry entry : entries) {
            waterSeries.getData().add(new XYChart.Data<>(entry.getDate().toString(), entry.getWater()));
        }
        barChart.getData().add(waterSeries);

        // Pie Chart: DayType distribution
        int normal = 0, workout = 0, sick = 0;
        for (DailyEntry entry : entries) {
            switch (entry.getDayType()) {
                case "Normal" -> normal++;
                case "Workout" -> workout++;
                case "Sick" -> sick++;
            }
        }
        pieChart.setData(FXCollections.observableArrayList(
                new PieChart.Data("Normal", normal),
                new PieChart.Data("Workout", workout),
                new PieChart.Data("Sick", sick)
        ));

        // Suggestions
        double avgWater = entries.stream().mapToDouble(DailyEntry::getWater).average().orElse(0);
        double avgSleep = entries.stream().mapToDouble(DailyEntry::getSleep).average().orElse(0);
        int avgSteps = (int) entries.stream().mapToInt(DailyEntry::getSteps).average().orElse(0);

        String suggestions = "Average Water: " + avgWater + "L\n" +
                "Average Sleep: " + avgSleep + "h\n" +
                "Average Steps: " + avgSteps + "\n";

        suggestionsArea.setText(suggestions);
    }

    private void clearInputFields() {
        datePicker.setValue(null);
        waterField.clear();
        sleepField.clear();
        stepsField.clear();
        bpSysField.clear();
        bpDiaField.clear();
        dayTypeChoice.setValue(null);
        notesArea.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void handleShowSummary() {
        updateCharts();
    }

    @FXML
    private void handleExportCSV() {
        System.out.println("Export CSV clicked!");
    }

    @FXML
    private void handleSaveTxt() {
        System.out.println("Save TXT clicked!");
    }

    @FXML
    private void handleLoadTxt() {
        System.out.println("Load TXT clicked!");
    }

    @FXML
    private void handleClearAll() {
        entries.clear();
        updateCharts();
    }
}
