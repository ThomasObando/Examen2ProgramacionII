package com.example.model;

public class Pirata {
    private int fila;
    private int colum;
    
    //Constructor
    public Pirata(int fila, int colum) {
        this.fila = fila;
        this.colum = colum;
    }

    //Calcula la nueva posicion del pirata segun en la direccion, sin aplicar el movimiento
    public int[] calcularNuevaPosicion(TipoDireccion direccion) {
        int nuevaFila = fila;
        int nuevaColum = colum;
        
        switch (direccion) {
            case NORTE: nuevaFila--; break;
            case SUR: nuevaFila++; break;
            case ESTE: nuevaColum++; break;
            case OESTE: nuevaColum--; break;
        }
        return new int[]{nuevaFila, nuevaColum};
    }
    
    //Getters y setters
    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return colum;
    }
    
    public void setPosicion(int fila, int colum) {
        this.fila = fila;
        this.colum = colum;
    }
}