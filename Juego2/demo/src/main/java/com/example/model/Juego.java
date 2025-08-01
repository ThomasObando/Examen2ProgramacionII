package com.example.model;

public class Juego {
//La clase partida tiene los atributos tablero y turno.
    private String [][] tablero;
// Empieza en 0 para que, tras 42 colocaciones, turno == 42.
    private int turno = 0;


//El metodo InicializarJuego inicializa el tablero a 0 de forma explicita.
//El tablero es una matriz de 7 columnas y 6 filas, donde cada celda se inicializa con "L"
//Debido a que Java indexa desde 0, las columnas van de 0 a 6 y las filas de 0 a 5.
    public void inicializarJuego() {
        tablero = new String [7][6];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = "L";
            }
        }
//Es para reiniciar el contador de turnos cada que comienza una nueva partida.
    turno = 0;
    }

    public String comprobarGanador() {
        // Comprobar filas
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length - 3; j++) {
                if (!tablero[i][j].equals("L") && tablero[i][j].equals(tablero[i][j + 1]) &&
                    tablero[i][j].equals(tablero[i][j + 2]) && tablero[i][j].equals(tablero[i][j + 3])) {
                        if (tablero[i][j].equals("Rojo")) {
                            return "Rojo";
                        } else if (tablero[i][j].equals("Blanco")) {
                            return "Blanco";
                    }
                }
            }
        }
        // Comprobar columnas
        for (int i = 0; i < tablero.length - 3; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                if (!tablero[i][j].equals("L") && tablero[i][j].equals(tablero[i + 1][j]) &&
                    tablero[i][j].equals(tablero[i + 2][j]) && tablero[i][j].equals(tablero[i + 3][j])) {
                    if (tablero[i][j].equals("Rojo")) {
                            return "Rojo";
                        } else if (tablero[i][j].equals("Blanco")) {
                            return "Blanco";
                    }
                }
            }
        }

        // Comprobar diagonales
        for (int i = 0; i < tablero.length - 3; i++) {
            for (int j = 0; j < tablero[i].length - 3; j++) {
                if (!tablero[i][j].equals("L") && tablero[i][j].equals(tablero[i + 1][j + 1]) &&
                    tablero[i][j].equals(tablero[i + 2][j + 2]) && tablero[i][j].equals(tablero[i + 3][j + 3])) {
                    if (tablero[i][j].equals("Rojo")) {
                            return "Rojo";
                        } else if (tablero[i][j].equals("Blanco")) {
                            return "Blanco";
                    }
                }
            }
        }

        for (int i = 3; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length - 3; j++) {
                if (!tablero[i][j].equals("L") && tablero[i][j].equals(tablero[i - 1][j + 1]) &&
                    tablero[i][j].equals(tablero[i - 2][j + 2]) && tablero[i][j].equals(tablero[i - 3][j + 3])) {
                    if (tablero[i][j].equals("Rojo")) {
                            return "Rojo";
                        } else if (tablero[i][j].equals("Blanco")) {
                            return "Blanco";
                    }
                }
            }
        }

// Comprobar si el tablero está lleno (mediante el turno) para determinar un empate.
        if (turno >= 7*6){
            return "Empate";
        }
        return null;
    }

    public String colocarFicha(int columna, Jugador jugador) {
    if (columna < 0 || columna >= tablero.length) {
            throw new IllegalArgumentException("Columna no válida. Debe estar entre 0 y " + (tablero.length - 1));
        }
    
    boolean colocado = false;
    for (int fila = 0; fila < tablero[columna].length; fila++) {
        if (tablero[columna][fila].equals("L")) {
            tablero[columna][fila] = jugador.getColorJugador();
            turno++;
            colocado = true;
            break;
        }
    }
    
    if (!colocado){
//Si no se puso ficha, entonces la columna esta llena.
        throw new IllegalArgumentException("Columna llena, elige otra!");
    }

    String resultado = comprobarGanador();
    if (resultado!= null) {
        return resultado;
        } else {
            return null;
        }
    }

    public String[][] getTablero() {
        return tablero;
    }

    public int getTurno() {
        return turno;
    }

    public String getCelda(int fila, int columna) {
        if (fila < 0 || fila >= tablero[0].length || columna < 0 || columna >= tablero.length) {
            throw new IllegalArgumentException("Índices fuera de rango.");
        }
        return tablero[fila][columna];
    }
}