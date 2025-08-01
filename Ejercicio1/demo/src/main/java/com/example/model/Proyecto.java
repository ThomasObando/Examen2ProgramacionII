package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    //Atributos
    private String nombre;
    private String descripcion;
    private String urlVideo;
    private Investigador responsable;
    private List<Investigador> investigadoresAsociados;
    //constructor
    public Proyecto() {
        investigadoresAsociados = new ArrayList<>();
    }
    public Proyecto(String nombre, String descripcion, String urlVideo, Investigador responsable) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.urlVideo = urlVideo;
        this.responsable = responsable;
        investigadoresAsociados = new ArrayList<>();
    }
    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrlVideo() {
        return urlVideo;
    }

    public void setUrlVideo(String urlVideo) {
        this.urlVideo = urlVideo;
    }

    public Investigador getResponsable() {
        return responsable;
    }

    public void setResponsable(Investigador responsable) {
        this.responsable = responsable;
    }

    public List<Investigador> getInvestigadoresAsociados() {
        return investigadoresAsociados;
    }

    public void setInvestigadoresAsociados(List<Investigador> investigadoresAsociados) {
        this.investigadoresAsociados = investigadoresAsociados;
    }
    //metodos
    public boolean agregarInvestigador(Investigador inv) {
        if (investigadoresAsociados.size() < 4) {
            investigadoresAsociados.add(inv);
            return true;
        }
        return false;
    
    }
}