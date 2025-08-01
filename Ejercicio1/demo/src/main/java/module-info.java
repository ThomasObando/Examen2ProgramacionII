module demo {
    requires javafx.controls;
    requires javafx.fxml;

    // Permitimos reflexión en el paquete 
    opens com.example.application to javafx.graphics, javafx.fxml;
    opens com.example.view to javafx.graphics, javafx.fxml;

    // Exportamos el paquete con el main() para que la JVM lo encuentre
    exports com.example.application;
    exports com.example.view;
    exports com.example.model;
}