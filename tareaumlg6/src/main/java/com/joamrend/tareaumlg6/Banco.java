package com.joamrend.tareaumlg6;

public interface Banco {

	/**
	 * 
	 * @param monto
	 */
	boolean procesarPago(double monto);

	/**
	 * 
	 * @param cedula
	 */
	boolean identificarCliente(int cedula);

}