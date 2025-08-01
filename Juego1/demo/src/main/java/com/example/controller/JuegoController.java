package com.example.controller;

import com.example.model.Tablero;
import com.example.model.TipoDireccion;

import java.util.Random;

public class JuegoController {
    private Tablero tablero;
    private int movimientos;
    private boolean juegoTerminado;
    private String mensajeFinal;
    
    //Constructor
    public JuegoController(Tablero tablero) {
        this.tablero = tablero;
        this.juegoTerminado = false;
        this.mensajeFinal = "";
    }
    
    public void iniciarJuego() {
        tablero.inicializarTablero(); //Reinicia el tablero
        movimientos = 0;
        juegoTerminado = false;
        mensajeFinal = "";
    }

    //Genera una direccion aleatoria (Norte, Sur, Este, Oeste)
    public TipoDireccion generarDireccionAleatoria() {
        Random random = new Random();
        int numero = random.nextInt(4);
        return TipoDireccion.values()[numero];
    }

    //Ejecuta un paso del juego: mueve al pirata, actualiza contadores y verifica estado
    //Retorna true si el juego debe continuar, false si ha terminado.
    public boolean ejecutarPaso() {
        if (juegoTerminado) {
            return false; //Determina si el juego ya termino
        }

        TipoDireccion direccion = generarDireccionAleatoria();
        boolean movioConExito = tablero.moverPirata(direccion); //Devuelve true si sigue vivo, false si murio o encontro tesoro

        movimientos++;

        if (!movioConExito) { //El pirata se ahogo o encontro el tesoro
            juegoTerminado = true;
            if (tablero.getPirata().getFila() == tablero.getTesoro().getFila() &&
                tablero.getPirata().getColumna() == tablero.getTesoro().getColumna()) {
                mensajeFinal = "¡El pirata encontró el tesoro!";
            } else { // Se ahogo
                mensajeFinal = "El pirata se ahogó";
            }
        } else if (movimientos >= 50) { //Se acabaron los movimientos
            juegoTerminado = true;
            mensajeFinal = "El pirata no encontró el tesoro";
        }
        return !juegoTerminado; //Determina que el juego no ha terminado
    }

    //Getters
    public int getMovimientos() {
        return movimientos;
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public String getMensajeFinal() {
        return mensajeFinal;
    }

	public Tablero getTablero() {
		return tablero;
	}
    
}