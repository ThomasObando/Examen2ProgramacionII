package com.example.model;

public class Tesoro {
    private int fila;
    private int colum;
    
    //Constructor
    public Tesoro(int fila, int colum) {
        this.fila = fila;
        this.colum = colum;
    }
    //Getters
    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return colum;
    }
}