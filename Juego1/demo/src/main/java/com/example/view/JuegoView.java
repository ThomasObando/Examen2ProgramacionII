package com.example.view;

import com.example.controller.JuegoController;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import com.example.model.Casilla;
import com.example.model.Tablero;

public class JuegoView {
    private final Stage primaryStage;
    private final JuegoController controller;
    
    private GridPane gridPane;
    private Text contadorMovimientos;
    private Text resultadoText;
    private Timeline gameTimeline;

    //Escenas del juego
    private Scene escenaPrincipal;
    private Scene escenaJuego;

    public JuegoView(Stage primaryStage, JuegoController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        primaryStage.setTitle("Juego del Pirata Pata de Palo");
        EscenasJuego();
    }

    // Configura las escenas principal y de juego
    public void EscenasJuego() {
        //Escena principal
        Button btnJugar = new Button("Iniciar Nuevo Juego");
        btnJugar.setFont(Font.font("Calibri", FontWeight.BOLD, 16));
        btnJugar.setTextFill(Color.BLACK);
        btnJugar.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
        btnJugar.setPadding(new Insets(10));
        //Titulo juego
        Label titulo = new Label("¡Juego del Pirata Pata de Palo!");
        titulo.setFont(Font.font("Algerian", FontWeight.EXTRA_BOLD, 40));
        titulo.setTextFill(Color.MAROON);
        //Layouts escena principal
        VBox layoutPrincipal = new VBox(50, titulo, btnJugar);
        layoutPrincipal.setBackground(new Background(new BackgroundFill(Color.CORNFLOWERBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
        layoutPrincipal.setPadding(new Insets(20));
        layoutPrincipal.setStyle("-fx-alignment: center;");
        escenaPrincipal = new Scene(layoutPrincipal, 720, 690);

        //Escena juego
        gridPane = new GridPane();
        gridPane.setAlignment(javafx.geometry.Pos.CENTER);
        contadorMovimientos = new Text("Movimientos: 0");
        contadorMovimientos.setFont(Font.font("Calibri", FontWeight.BOLD, 20));
        contadorMovimientos.setFill(Color.BLACK);
        resultadoText = new Text();
        resultadoText.setFont(Font.font("Calibri", FontWeight.BOLD, 20));
        resultadoText.setFill(Color.BLACK);
        
        //Accion del btnJugar
        btnJugar.setOnAction(e -> mostrarEscenaJuego());
        
        //Boton para empezar el juego
        Button btnIniciarMovimientos = new Button("Comenzar Aventura");
        btnIniciarMovimientos.setFont(Font.font("Calibri", FontWeight.BOLD, 16));
        btnIniciarMovimientos.setTextFill(Color.BLACK);
        btnIniciarMovimientos.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
        btnIniciarMovimientos.setPadding(new Insets(10));
        
        //Acciones del btnIniciarMovimientos, al aplastarlo reiniciamos el juego y empieza a moverse
        btnIniciarMovimientos.setOnAction(e -> {
            controller.iniciarJuego(); 
            actualizarVistaTablero(); 
            contadorMovimientos.setText("Movimientos: 0");
            resultadoText.setText(""); 
            iniciarMovimiento(); 
        });
        //Layouts escena juego
        VBox layoutJuego = new VBox(20, gridPane, contadorMovimientos, btnIniciarMovimientos, resultadoText);
        layoutJuego.setBackground(new Background(new BackgroundFill(Color.CORNFLOWERBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
        layoutJuego.setPadding(new Insets(20));
        layoutJuego.setStyle("-fx-alignment: center;");
        
        //Escena juego
        escenaJuego = new Scene(layoutJuego, 720, 690);
        
        primaryStage.setScene(escenaPrincipal);
        primaryStage.show();
    }

    //Muestra la escena del juego y prepara un nuevo juego
    private void mostrarEscenaJuego() {
        if (gameTimeline != null) {
            gameTimeline.stop(); //Detiene la animacion previa
        }
        controller.iniciarJuego(); //Reiniciar el estado del juego en el controlador
        actualizarVistaTablero(); //Dibujar el tablero inicial
        contadorMovimientos.setText("Movimientos: 0");
        resultadoText.setText("");
        primaryStage.setScene(escenaJuego);
    }

    // Dibuja el estado actual del tablero
    private void actualizarVistaTablero() {
        gridPane.getChildren().clear();
        Tablero currentTablero = controller.getTablero();
        int boardN = currentTablero.getN();
        int tileSize = 40; //Constante para el tamaño de la baldosa

        for (int i = 0; i < boardN; i++) {
            for (int j = 0; j < boardN; j++) {
                Rectangle rect = new Rectangle(tileSize, tileSize);
                Casilla casilla = currentTablero.obtenerCasilla(i, j);

                //Colores base de las casillas
                switch (casilla.getTipo()) {
                    case AGUA: rect.setFill(Color.DEEPSKYBLUE); break;
                    case TIERRA: rect.setFill(Color.BISQUE); break;
                    case PUENTE: rect.setFill(Color.SADDLEBROWN); break;
                    case TESORO: rect.setFill(Color.GOLD); break;
                    case PIRATA: rect.setFill(Color.ORANGERED); break; 
                    default: rect.setFill(Color.BISQUE);
                }

                //Colores que tendran todo el juego el pirata y el tesoro
                if (currentTablero.getPirata().getFila() == i && currentTablero.getPirata().getColumna() == j) {
                    rect.setFill(Color.ORANGERED);
                }
                else if (currentTablero.getTesoro().getFila() == i && currentTablero.getTesoro().getColumna() == j) {
                    rect.setFill(Color.GOLD);
                }


                rect.setStroke(Color.BLACK);
                gridPane.add(rect, j, i);
            }
        }
    }

    //Inicia el movimiento del pirata
    private void iniciarMovimiento() {
        if (gameTimeline != null) {
            gameTimeline.stop();
        }

        gameTimeline = new Timeline(new KeyFrame(Duration.seconds(0.75), e -> {
        boolean juegoContinua = controller.ejecutarPaso(); //Ejecuta un paso del juego

        contadorMovimientos.setText("Movimientos: " + controller.getMovimientos());
        actualizarVistaTablero(); //Redibuja el tablero con la nueva posicion del pirata

        if (!juegoContinua) { //Si el controlador indica que el juego ha terminado
            gameTimeline.stop(); // Detiene el juego
            mostrarResultado(); // Mostrar el mensaje final(viene desde controller)
        }
        }));
        gameTimeline.setCycleCount(Timeline.INDEFINITE);
        gameTimeline.play();
    }

    // Muestra el resultado final del juego
    private void mostrarResultado() {
        resultadoText.setText(controller.getMensajeFinal());
    }
}
