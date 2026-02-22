package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.List;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public abstract class Cliente {
	
	private List<Tiquete> tiquetesSinUsar;
	private List<Tiquete> tiquetesUsados;
	
	public Cliente() {
		tiquetesSinUsar = new ArrayList<Tiquete>();
		tiquetesUsados = new ArrayList<Tiquete>();
	}
	
	public abstract String getTipoCliente();
	
	public abstract String getIdentificador();
	
	public void agregarTiquete(Tiquete tiquete) {
		tiquetesSinUsar.add(tiquete);
	}
	
	public int calcularValorTotalTiquetes() {
		int valorTotal = 0;
		for(Tiquete tiquete : tiquetesSinUsar) {
			valorTotal += tiquete.getTarifa();
		}
		
		return valorTotal;
	}

	public void usarTiquetes(Vuelo vuelo) {
		List<Tiquete> listaTiquetes = new ArrayList<>(vuelo.getTiquetes().values());
		
		for(Tiquete tiquete : listaTiquetes) {
			if(tiquetesSinUsar.contains(tiquete)) {
				tiquete.marcarComoUsado();
				tiquetesUsados.add(tiquete);
				tiquetesSinUsar.remove(tiquete);
			}
		}
	}
}
