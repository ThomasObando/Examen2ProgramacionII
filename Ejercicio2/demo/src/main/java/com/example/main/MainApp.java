package com.example.main;

import javafx.application.Application;
import javafx.stage.Stage;
import com.example.view.BancoView;

public class MainApp extends Application {

    @Override
    public void start(@SuppressWarnings("exports") Stage primaryStage) {
        BancoView.primaryStage(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}