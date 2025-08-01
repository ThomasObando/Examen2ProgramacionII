package com.example.model;

public class ProyectoEmprendimiento extends Proyecto{
    private double financiamiento;
    private double metaFinanciamiento;
    private Investigador responsable;

    public double getFinanciamiento() {
        return financiamiento;
    }

     public void setFinanciamiento(double financiamiento) {
        this.financiamiento = financiamiento;
    }

    public double getMetaFinanciamiento() {
        return metaFinanciamiento;
    }

    public void setMetaFinanciamiento(double metaFinanciamiento) {
        this.metaFinanciamiento = metaFinanciamiento;
    }

    public Investigador getResponsable() {
        return responsable;
    }

    public void setResponsable(Investigador responsable) {
        this.responsable = responsable;
    }
}