package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public abstract class CalculadoraTarifas {
	
	public static final double IMPUESTO = 0.28;
	
	protected abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);
	
	protected abstract double calcularPorcentajeDescuento(Cliente cliente);
	
	public int calcularTarifa(Vuelo vuelo, Cliente cliente) {
		
		int costoTotal = (int) (calcularCostoBase(vuelo, cliente) - calcularPorcentajeDescuento(cliente));
		double impuesto = calcularValorImpuestos(calcularCostoBase(vuelo, cliente));
		
		int tarifaTotal = (int) (costoTotal + impuesto);
		return tarifaTotal;
	}

	protected int calcularDistanciaVuelo(Ruta ruta) {
		int distancia = Aeropuerto.calcularDistancia(ruta.getOrigen(), ruta.getDestino());
		return distancia;
	}
	
	protected int calcularValorImpuestos(int costoBase) {
		int impuesto = (int) (costoBase * IMPUESTO);
		return impuesto;
	}
}
