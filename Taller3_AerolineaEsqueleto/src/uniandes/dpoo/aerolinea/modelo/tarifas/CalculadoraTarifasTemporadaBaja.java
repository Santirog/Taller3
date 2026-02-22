package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {
	
	protected final int COSTO_POR_KM_NATURAL = 600;
	protected final int COSTO_POR_KM_CORPORATIVO = 900;
	protected final double DESCUENTO_PEQ = 0.02;
	protected final double DESCUENTO_MEDIANAS = 0.1;
	protected final double DESCUENTO_GRANDES = 0.2;
	
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
		int costoKilometro = COSTO_POR_KM_NATURAL;
		
		if(cliente.getTipoCliente().equalsIgnoreCase("Corporativo")) {
			costoKilometro = COSTO_POR_KM_CORPORATIVO;
		}
		
		int costoBase = (super.calcularDistanciaVuelo(vuelo.getRuta()) * costoKilometro);
		return costoBase;
	}
	
	public double calcularPorcentajeDescuento(Cliente cliente) {
		double descuento = 0;
		
		if(cliente.getTipoCliente().equalsIgnoreCase("Corporativo")) {
			ClienteCorporativo clienteCorporativo = (ClienteCorporativo) cliente;
			int tamano = clienteCorporativo.getTamanoEmpresa();
			
			if(tamano == 1) {
				descuento = 0.2;
			}
			else if(tamano == 2) {
				descuento = 0.1;
			}
			else {
				descuento = 0.02;
			}
		}
		
		return descuento;
	}
}
