package uniandes.dpoo.aerolinea.modelo;

import java.util.HashMap;
import java.util.Map;

import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public class Vuelo {
	
	private Avion avion;
	private String fecha;
	private Ruta ruta;
	private Map<String, Tiquete> tiquetes;
	
	
	public Vuelo(Ruta ruta, String fecha, Avion avion) {
		this.avion = avion;
		this.fecha = fecha;
		this.ruta = ruta;
		
		tiquetes = new HashMap<String, Tiquete>();
	}
	
	public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad) throws VueloSobrevendidoException{
		int tarifa = calculadora.calcularTarifa(this, cliente);
		
		int i = 0;
		boolean completado = false;
		
		while(!completado) {
			Tiquete tiquete = GeneradorTiquetes.generarTiquete(this, cliente, tarifa);
			
			if(!GeneradorTiquetes.validarTiquete(tiquete.getCodigo())) {
				GeneradorTiquetes.registrarTiquete(tiquete);
				this.tiquetes.put((cliente.getIdentificador() + Integer.toString(i)), tiquete);
				i ++;
				
				if(i >= cantidad) {
					completado = true;
				}
			}
		}	
		return tarifa * cantidad;
	}

	// Getter
	public Avion getAvion() {
		return avion;
	}

	public String getFecha() {
		return fecha;
	}

	public Ruta getRuta() {
		return ruta;
	}
	
	public Map<String, Tiquete> getTiquetes() {
		return tiquetes;
	}
	
	// Setter
	public void setAvion(Avion avion) {
		this.avion = avion;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public void setRuta(Ruta ruta) {
		this.ruta = ruta;
	}

	public void setTiquetes(Map<String, Tiquete> tiquetes) {
		this.tiquetes = tiquetes;
	}
	
}
