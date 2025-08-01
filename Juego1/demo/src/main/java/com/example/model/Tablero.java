package com.example.model;

import java.util.Random;

public class Tablero {

    private final int N; //Tamaño del tablero
    private Casilla[][] grid;
    private Pirata pirata;
    private Tesoro tesoro;
    private TipoCasilla tipoCasillaPrePirata; //Guarda el tipo de casilla original antes de que el pirata la ocupe

    public Tablero(int N) {
        this.N = N;
        this.grid = new Casilla[N][N];
    }

    public void inicializarTablero() {
        Random rand = new Random();

        //Inicializa todas las casillas del tablero
        for (int fila = 0; fila < N; fila++) {
            for (int colum = 0; colum < N; colum++) {
                if (fila == 0 || fila == N - 1 || colum == 0 || colum == N - 1) { //Detecta si es el borde del tablero
                    if ((fila == 0 && colum == N - 1) || (fila == N - 1 && colum == 0)) { //Detecta la esquina sup.derecha o inf.izquierda
                        grid[fila][colum] = new Casilla(TipoCasilla.PUENTE);
                    } else {
                        grid[fila][colum] = new Casilla(TipoCasilla.AGUA); 
                    }
                } else { //Si no es un borde del tablero se llena lo demas de tierra
                    grid[fila][colum] = new Casilla(TipoCasilla.TIERRA);
                }
            }
        }

        //Colocar Pirata
        int pirataFila, pirataColum;
        do {
        	pirataFila = rand.nextInt(N);
        	pirataColum = rand.nextInt(N);
        } while (!grid[pirataFila][pirataColum].transitable()); //Determina que sea transitable
        
        pirata = new Pirata(pirataFila, pirataColum);
        tipoCasillaPrePirata = grid[pirataFila][pirataColum].getTipo(); //Guardar el tipo original de la casilla del pirata
        grid[pirataFila][pirataColum].setTipo(TipoCasilla.PIRATA);

        //Colocar Tesoro
        int tesoroFila, tesoroColum;
        do {
        	tesoroFila = rand.nextInt(N);
        	tesoroColum = rand.nextInt(N);
        } while (!grid[tesoroFila][tesoroColum].transitable() ||
        		(tesoroFila == pirataFila && tesoroColum == pirataColum)); //Determina si es transitable y que no este en la posicion de pirata
        
        tesoro = new Tesoro(tesoroFila, tesoroColum);
        grid[tesoroFila][tesoroColum].setTipo(TipoCasilla.TESORO);
    }

    public Casilla obtenerCasilla(int fila, int colum) {
        if (esPosicionValida(fila, colum)) {
            return grid[fila][colum];
        }
        return null; 
    }

    public boolean esPosicionValida(int fila, int colum) {
        return fila >= 0 && fila < N && colum >= 0 && colum < N; //Determina limites del tablero
    }

    //false si se ahoga o encuentra el tesoro.
    public boolean moverPirata(TipoDireccion direccion) {
        int[] nuevaPos = pirata.calcularNuevaPosicion(direccion);
        int nuevaFila = nuevaPos[0];
        int nuevaColumna = nuevaPos[1];

        //Validar si la nueva posicion esta fuera de los limites
        if (!esPosicionValida(nuevaFila, nuevaColumna)) {
            //El pirata se ahoga al intentar salir del tablero
            return false; 
        }

        Casilla destino = obtenerCasilla(nuevaFila, nuevaColumna);

        //Validar si la nueva posicion es AGUA
        if (destino.getTipo() == TipoCasilla.AGUA) {
            //El pirata se ahoga al caer al agua
            return false;
        }

        //Restaurar la casilla actual del pirata a su tipo original
        grid[pirata.getFila()][pirata.getColumna()].setTipo(tipoCasillaPrePirata);
        //Actauliza posicion
        pirata.setPosicion(nuevaFila, nuevaColumna);
        //Revisa si pirata llego al tesoro
         if (nuevaFila == tesoro.getFila() && nuevaColumna == tesoro.getColumna()) {
            // El pirata encontró el tesoro
            grid[nuevaFila][nuevaColumna].setTipo(TipoCasilla.PIRATA); // Mover el pirata a la casilla del tesoro para dibujarlo
            return false; //El juego termina
        }

        //Si el juego continua, guardar el tipo de la nueva casilla y actualizarla con el pirata
        tipoCasillaPrePirata = destino.getTipo(); //Guardar el tipo de la casilla que el pirata ahora ocupa
        grid[nuevaFila][nuevaColumna].setTipo(TipoCasilla.PIRATA); //Actualizar la casilla con el pirata
        
        return true;
    }

    // Getters
    public Casilla[][] getGrid() {
        return grid;
    }

    public Pirata getPirata() {
        return pirata;
    }

    public Tesoro getTesoro() {
        return tesoro;
    }

    public int getN() {
        return N;
    }
}
