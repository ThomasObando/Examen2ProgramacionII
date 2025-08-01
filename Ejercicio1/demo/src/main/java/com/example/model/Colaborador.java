package com.example.model;

import java.util.Set;
import java.util.HashSet;

public class Colaborador extends Usuario{
    private Set<Proyecto> proyectosSeguidos = new HashSet<>();
    private double cantidadDonada = 0;

    //seguirProyecto actúa como el setter de proyectosSeguidos
    //y permite agregar un proyecto a la lista de proyectos seguidos por el colaborador.
    public void seguirProyecto(Proyecto proyecto) {
        if (proyecto != null) {
            proyectosSeguidos.add(proyecto);
        }
    }
    //donar actúa como el setter de cantidadDonada
    //y permite al colaborador donar una cantidad a un proyecto de emprendimiento.
    //Si la cantidad donada no supera la meta de financiamiento del proyecto,
    //se actualiza el financiamiento del proyecto.
    //Además, se actualiza la cantidad total donada por el colaborador.
    public void donar(ProyectoEmprendimiento proyecto, double cantidad) {
        if (proyecto != null && cantidad > 0) {
            if (cantidad + proyecto.getFinanciamiento() <= proyecto.getMetaFinanciamiento()){
                proyecto.setFinanciamiento(cantidad + proyecto.getFinanciamiento());
            }
        }
        this.cantidadDonada += cantidad;
    }

    public double getCantidadDonada() {
        return cantidadDonada;
    }

    public Set<Proyecto> getProyectosSeguidos() {
        return proyectosSeguidos;
    }

    public double getCantidadDonadaTotal() {
        return cantidadDonada;
    }
}
