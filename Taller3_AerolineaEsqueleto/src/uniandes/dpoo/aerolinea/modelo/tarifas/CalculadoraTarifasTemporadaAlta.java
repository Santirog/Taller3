package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaAlta extends CalculadoraTarifas {
	protected final int COSTO_POR_KM = 1000;
	
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
		int costoBase = (super.calcularDistanciaVuelo(vuelo.getRuta()) * COSTO_POR_KM);
		return costoBase;
	}
	
	public double calcularPorcentajeDescuento(Cliente cliente) {
		return 0;
	}

}
