module HealthTracker {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.health_tracker to javafx.fxml;       // main package
    opens com.example.health_tracker.controllers to javafx.fxml; // controllers package

    exports com.example.health_tracker;
    exports com.example.health_tracker.controllers;   // যদি অন্য module থেকে access দরকার হয়
}
