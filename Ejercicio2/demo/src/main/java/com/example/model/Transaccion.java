package com.example.model;

import java.time.LocalDate;

public class Transaccion {
	//atributos
	private TipoTransaccion tipo;
	private double monto;
	private LocalDate fecha;
	
	//constructor
	public Transaccion(TipoTransaccion tipo, double monto, LocalDate fecha) {
		this.tipo = tipo;
		this.monto = monto;
		this.fecha = fecha;
	}

	//getters
	public TipoTransaccion getTipo() {
		return tipo;
	}

	public double getMonto() {
		return monto;
	}

	public LocalDate getFecha() {
		return fecha;
	}
	
}
