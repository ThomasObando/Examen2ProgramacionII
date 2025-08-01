package com.example.controller;

// Importación de clases del modelo y de JavaFX necesarias
import com.example.model.Juego;
import com.example.model.Jugador;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

// Clase que controla la vista FXML del juego
public class ControladorJuego implements Initializable {

    // Elementos definidos en el archivo FXML con fx:id
    @FXML private GridPane rejillaTablero;
    @FXML private HBox contenedorBotonesColumnas;
    @FXML private Label etiquetaTurno;

    // Lógica del juego y jugadores
    private Juego juego;
    private Jugador jugadorRojo;
    private Jugador jugadorBlanco;
    private Jugador jugadorActual;

    // Representación gráfica de las fichas (círculos en el tablero)
    private Circle[][] circulos = new Circle[6][7];

    // Método llamado automáticamente al cargar la vista FXML
    @Override
    public void initialize(URL ubicacion, ResourceBundle recursos) {
        // Inicializa el juego y crea un tablero vacío
        juego = new Juego();
        juego.inicializarJuego();

        // Crea objetos jugador para rojo y blanco
        jugadorRojo = new Jugador();
        jugadorBlanco = new Jugador();

        // Pide el nombre del jugador rojo
        TextInputDialog dialogoRojo = new TextInputDialog("Jugador 1");
        dialogoRojo.setTitle("Nombre del Jugador Rojo");
        dialogoRojo.setHeaderText(null);
        dialogoRojo.setContentText("Ingrese el nombre del jugador Rojo:");
        Optional<String> nombreRojo = dialogoRojo.showAndWait();
        jugadorRojo.setNombre(nombreRojo.orElse("Jugador 1"));
        jugadorRojo.setColor("Rojo");

        // Pide el nombre del jugador blanco
        TextInputDialog dialogoBlanco = new TextInputDialog("Jugador 2");
        dialogoBlanco.setTitle("Nombre del Jugador Blanco");
        dialogoBlanco.setHeaderText(null);
        dialogoBlanco.setContentText("Ingrese el nombre del jugador Blanco:");
        Optional<String> nombreBlanco = dialogoBlanco.showAndWait();
        jugadorBlanco.setNombre(nombreBlanco.orElse("Jugador 2"));
        jugadorBlanco.setColor("Blanco");

        // Jugador rojo inicia
        jugadorActual = jugadorRojo;
        actualizarEtiquetaTurno();

        // Crea botones para cada columna del tablero
        for (int col = 0; col < 7; col++) {
            Button boton = new Button(String.valueOf(col + 1));
            boton.setPrefWidth(40); // Ancho fijo
            // Asigna evento de clic para colocar ficha
            boton.setOnAction(e -> manejarClicColumna(Integer.parseInt(boton.getText()) - 1));
            contenedorBotonesColumnas.getChildren().add(boton);
        }

        // Crea visualmente el tablero con círculos vacíos
        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 7; col++) {
                Circle circulo = new Circle(25); // Radio 25 px
                circulo.setFill(Color.TRANSPARENT); // Sin color por defecto
                circulo.setStroke(Color.BLACK); // Borde negro
                circulo.setStrokeWidth(2); // Grosor del borde
                GridPane.setMargin(circulo, new javafx.geometry.Insets(3)); // Margen entre círculos
                circulos[fila][col] = circulo;
                rejillaTablero.add(circulo, col, fila); // Agrega al GridPane
            }
        }
    }

    // Maneja lo que ocurre al hacer clic en un botón de columna
    private void manejarClicColumna(int columna) {
        try {
            // Coloca ficha y obtiene resultado si hay ganador o empate
            String resultado = juego.colocarFicha(columna, jugadorActual);
            actualizarVistaTablero(); // Actualiza la interfaz

            if (resultado != null) { // Si alguien ganó o hubo empate
                if ("Empate".equals(resultado)) {
                    mostrarAlerta("¡Empate!", "El tablero está lleno sin ganador.");
                } else {
                    // Determina nombre del ganador según el color
                    String nombreGanador = "Rojo".equals(resultado)
                            ? jugadorRojo.getNombre()
                            : jugadorBlanco.getNombre();
                    mostrarAlerta("¡Tenemos un ganador!", "Ha ganado: " + nombreGanador + " (" + resultado + ")");
                }
                deshabilitarBotonesColumnas(); // No se puede seguir jugando
            } else {
                // Cambia el turno si no ha terminado el juego
                jugadorActual = (jugadorActual == jugadorRojo) ? jugadorBlanco : jugadorRojo;
                actualizarEtiquetaTurno();
            }
        } catch (IllegalArgumentException e) {
            // Si el jugador intenta colocar en una columna llena o inválida
            mostrarAlerta("Movimiento no válido", e.getMessage());
        }
    }

    // Método invocado desde el botón "Reiniciar Juego"
    @FXML
    private void reiniciarJuego() {
        juego.inicializarJuego(); // Reinicia el estado lógico
        jugadorActual = jugadorRojo; // Reinicia el turno
        actualizarVistaTablero(); // Limpia el tablero gráfico
        actualizarEtiquetaTurno(); // Actualiza etiqueta de turno
        habilitarBotonesColumnas(); // Vuelve a habilitar botones
    }

    // Actualiza los círculos del tablero visual según la matriz lógica
    private void actualizarVistaTablero() {
        String[][] tablero = juego.getTablero();
        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 7; col++) {
                String celda = tablero[col][fila]; // Nota: columnas primero
                Circle circulo = circulos[5 - fila][col]; // Invertimos para que 0 esté abajo
                if ("Rojo".equals(celda)) {
                    circulo.setFill(Color.RED);
                } else if ("Blanco".equals(celda)) {
                    circulo.setFill(Color.WHITE);
                } else {
                    circulo.setFill(Color.TRANSPARENT); // Celda vacía
                }
            }
        }
    }

    // Actualiza la etiqueta de turno con el nombre y color del jugador actual
    private void actualizarEtiquetaTurno() {
        etiquetaTurno.setText("Turno: " + jugadorActual.getNombre() + " (" + jugadorActual.getColorJugador() + ")");
    }

    // Desactiva los botones de columnas para evitar más movimientos
    private void deshabilitarBotonesColumnas() {
        contenedorBotonesColumnas.getChildren().forEach(nodo -> nodo.setDisable(true));
    }

    // Activa los botones de columna (por ejemplo tras reiniciar)
    private void habilitarBotonesColumnas() {
        contenedorBotonesColumnas.getChildren().forEach(nodo -> nodo.setDisable(false));
    }

    // Muestra una ventana emergente informativa
    private void mostrarAlerta(String titulo, String contenido) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait(); // Espera que el usuario cierre la ventana
    }

    // Método para cerrar la ventana (asociado al botón "Salir" del FXML)
    @FXML
    private void salir() {
        Stage stage = (Stage) etiquetaTurno.getScene().getWindow();
        stage.close(); // Cierra la aplicación
    }

}
