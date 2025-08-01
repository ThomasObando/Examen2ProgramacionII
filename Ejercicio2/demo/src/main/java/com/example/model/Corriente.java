package com.example.model;

public class Corriente extends Cuenta {
	
	//constructor
	public Corriente(int numero, double saldo, Cliente cliente) {
		super(numero, saldo, cliente);
	}
	
	//metodo checkCuenta heredado
	@Override
	public boolean checkCuenta(double monto) {
        //restriccion de sobregiro
		if(monto>saldo) {
			return false;
		}
		
		return true;
	}

}
