package com.example.model;

public class Investigador extends Usuario{
    //atributos de un investigador
    private String paginaWeb;
    private String areaExperiencia;
    //constructor
    public Investigador () {
    }
    public Investigador(String nombre, String paginaWeb, String areaExperiencia) {
        super (nombre);
        this.paginaWeb = paginaWeb;
        this.areaExperiencia = areaExperiencia;
    }
    //getters y setters

    public String getPaginaWeb() {
        return paginaWeb;
    }

    public void setPaginaWeb(String paginaWeb) {
        this.paginaWeb = paginaWeb;
    }

    public String getAreaExperiencia() {
        return areaExperiencia;
    }

    public void setAreaExperiencia(String areaExperiencia) {
        this.areaExperiencia = areaExperiencia;
    }
    @Override
    public String toString() {
        return getNombre();
    }

}
