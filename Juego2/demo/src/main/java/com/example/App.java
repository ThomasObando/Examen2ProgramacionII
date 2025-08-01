package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application { // La clase principal debe extender Application

    @Override
    public void start(@SuppressWarnings("exports") Stage stage) throws IOException {
        // Carga el archivo FXML de tu vista
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/Vista.fxml"));
        
        // Crea una nueva escena con la vista cargada
        Scene scene = new Scene(fxmlLoader.load(), 600, 700); // Ajusta el tamaño según necesites
        
        // Opcional: Cargar un archivo CSS para estilos
        // scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        // Establece el título de la ventana
        stage.setTitle("Conecta 4!");
        
        // Asigna la escena al escenario (ventana)
        stage.setScene(scene);
        
        // Muestra la ventana
        stage.show();
    }

    public static void main(String[] args) {
        // Lanza la aplicación JavaFX
        launch();
    }
}