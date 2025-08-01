package com.example.model;

public class Jugador {
//Como caracteristica añadida, tenemos el nombre del jugador.
    private String nombre;
    private String colorJugador;

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setColor(String color){
        if (color.equals("Rojo") || color.equals("Blanco")) {
            this.colorJugador = color;
        } else {
            throw new IllegalArgumentException("Color no válido. Debe ser 'Rojo' o 'Blanco'.");
        }
    }

    public String getColorJugador() {
        return colorJugador;
    }
}
