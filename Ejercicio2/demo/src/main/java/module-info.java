module com.example {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.main to javafx.fxml, javafx.graphics;
    exports com.example.main;
}