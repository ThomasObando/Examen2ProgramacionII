package com.example.main;

import com.example.controller.JuegoController;
import javafx.application.Application;
import javafx.stage.Stage;
import com.example.model.Tablero;
import com.example.view.JuegoView;

public class Main extends Application {

    private static final int TAMANO_TABLERO = 12;

    @Override
    public void start(@SuppressWarnings("exports") Stage primaryStage) {
        Tablero tablero = new Tablero(TAMANO_TABLERO);
        JuegoController controller = new JuegoController(tablero);
        JuegoView view = new JuegoView(primaryStage, controller);

        view.EscenasJuego();
    }

    public static void main(String[] args) {
        launch(args);
    }
}