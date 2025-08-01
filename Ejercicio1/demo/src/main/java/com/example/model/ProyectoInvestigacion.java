package com.example.model;

public class ProyectoInvestigacion extends Proyecto{
    //constructor
    public ProyectoInvestigacion() {
        super();
    }
    public ProyectoInvestigacion(String nombre, String descripcion, String urlVideo, Investigador responsable) {
        super(nombre, descripcion, urlVideo, responsable);
    }
    
}
