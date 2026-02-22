package uniandes.dpoo.aerolinea.tiquetes;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class Tiquete {
	
	private Cliente cliente;
	private Vuelo vuelo;
	private String codigo;
	private int tarifa;
	private boolean usado;
	
	public Tiquete(String codigo, Vuelo vuelo, Cliente clienteComprador, int tarifa) {
		this.codigo = codigo;
		this.vuelo = vuelo;
		this.cliente = clienteComprador;
		this.tarifa = tarifa;
		
		this.cliente.agregarTiquete(this);
	}

	// Getter
	public Cliente getCliente() {
		return cliente;
	}
	
	public Vuelo getVuelo() {
		return vuelo;
	}
	
	public String getCodigo() {
		return codigo;
	}

	public int getTarifa() {
		return tarifa;
	}

	// Setter
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public void setTarifa(int tarifa) {
		this.tarifa = tarifa;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	public void setVuelo(Vuelo vuelo) {
		this.vuelo = vuelo;
	}
	
	// Used
	public boolean esUsado() {
		return usado;
	}

	public void marcarComoUsado() {
		this.usado = true;
	}
}