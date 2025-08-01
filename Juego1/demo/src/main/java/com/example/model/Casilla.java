package com.example.model;

public class Casilla {
	private TipoCasilla tipo;	//tipos de celdas    
	
	//constructor
	public Casilla(TipoCasilla tipo) {
		this.tipo = tipo;
	}
	
	//Funcion determina si es transitable
	public boolean transitable() {
        return tipo == TipoCasilla.TIERRA;
    }
    
	//getters y setters
	public TipoCasilla getTipo() {
		return tipo;
	}

	public void setTipo(TipoCasilla tipo) {
		this.tipo = tipo;
	}
}