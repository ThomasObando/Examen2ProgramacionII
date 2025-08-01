package com.example.model;

public abstract class Usuario {
    //Se conoce de cualquier usuario solo su nombre
    private String nombre;

    //constructor
    public Usuario () {
    }

    public Usuario (String nombre) {
        this.nombre = nombre;
    }
    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
