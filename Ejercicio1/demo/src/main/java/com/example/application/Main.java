package com.example.application;

import javafx.application.Application;
import javafx.stage.Stage;
import com.example.view.MainApp;   

public class Main extends Application {
    @Override
    public void start(@SuppressWarnings("exports") Stage primaryStage) {
        
        MainApp.initPrimaryStage(primaryStage);
    }

      public static void main (String[] args) {
        launch(args);
    }
}
