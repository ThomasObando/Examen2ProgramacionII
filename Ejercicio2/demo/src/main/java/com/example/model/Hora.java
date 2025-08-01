package com.example.model;

import java.time.LocalDate; 
//(Singleton)
public class Hora {
    private static Hora instancia;

    private Hora() {
    	
    }
    //metodo genera hora actual
    public static Hora getInstance() {
        if (instancia == null) {
            instancia = new Hora();
        }
        return instancia;
    }
    //metodo retorna el dia actual
    public LocalDate today() {
        return LocalDate.now();
    }
    //metodo retorna el año actual
    public int year(LocalDate fecha) {
        return fecha.getYear();
    }
}
