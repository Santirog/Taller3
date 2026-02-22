package uniandes.dpoo.aerolinea.modelo;

public class Avion {
	private int capacidad;
	private String nombre;
	
	
	public Avion(String nombre, int capacidad) {
		this.nombre = nombre;
		this.capacidad = capacidad;
	}

	// Getter
	public int getCapacidad() {
		return capacidad;
	}

	public String getNombre() {
		return nombre;
	}

	// Setter
	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}